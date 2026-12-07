package blog.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class Demo04ThreadPoolExecutor {
    private Demo04ThreadPoolExecutor() { }

    static ThreadFactory namedFactory(String prefix) {
        AtomicInteger ids = new AtomicInteger();
        return task -> new Thread(task, prefix + "-" + ids.incrementAndGet());
    }

    public static void main(String[] args) throws Exception {
        BlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(2);
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 2, 0, TimeUnit.MILLISECONDS, queue,
                namedFactory("demo-pool"), new ThreadPoolExecutor.CallerRunsPolicy());
        List<Future<Long>> futures = new ArrayList<>();
        try {
            for (int i = 0; i < 8; i++) {
                long submitted = System.nanoTime();
                futures.add(executor.submit(() -> {
                    long waiting = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - submitted);
                    long start = System.nanoTime();
                    Thread.sleep(40);
                    System.out.printf("thread=%s queueWaitMs=%d executionMs=%d%n", Thread.currentThread().getName(), waiting,
                            TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
                    return waiting;
                }));
            }
            for (Future<Long> future : futures) future.get();
            System.out.println("largestPool=" + executor.getLargestPoolSize() + ", queueCapacity=" + queue.remainingCapacity());
        } finally { executor.shutdown(); executor.awaitTermination(5, TimeUnit.SECONDS); }
    }
}
