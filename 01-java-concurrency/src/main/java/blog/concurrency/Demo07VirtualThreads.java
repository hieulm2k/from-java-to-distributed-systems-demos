package blog.concurrency;

import java.util.concurrent.*;

public final class Demo07VirtualThreads {
    private Demo07VirtualThreads() { }
    static long run(ExecutorService executor, int tasks, Semaphore downstream) throws InterruptedException {
        long start = System.nanoTime();
        try {
            for (int i = 0; i < tasks; i++) executor.submit(() -> { downstream.acquireUninterruptibly(); try { Thread.sleep(20); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } finally { downstream.release(); } });
        } finally { executor.shutdown(); executor.awaitTermination(10, TimeUnit.SECONDS); }
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
    }
    public static void main(String[] args) throws InterruptedException {
        int tasks = 100;
        System.out.println("platformMs=" + run(Executors.newFixedThreadPool(20), tasks, new Semaphore(20)));
        System.out.println("virtualMs=" + run(Executors.newVirtualThreadPerTaskExecutor(), tasks, new Semaphore(20)));
        System.out.println("Times are workload-dependent; this is not a rigorous benchmark. Semaphore represents downstream capacity.");
    }
}
