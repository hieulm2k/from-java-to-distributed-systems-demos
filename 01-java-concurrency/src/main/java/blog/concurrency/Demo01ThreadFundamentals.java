package blog.concurrency;

import java.util.concurrent.CountDownLatch;

public final class Demo01ThreadFundamentals {
    private Demo01ThreadFundamentals() { }

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> System.out.println("start(): " + Thread.currentThread().getName()), "worker-thread");
        System.out.println("Before start: " + worker.getState());
        worker.start();
        worker.join();
        System.out.println("After join: " + worker.getState());

        // Thread.run() does not create a new thread; it executes on the caller.
        Thread direct = new Thread(() -> System.out.println("run(): " + Thread.currentThread().getName()), "direct-thread");
        direct.run();

        CountDownLatch entered = new CountDownLatch(1);
        Thread daemon = new Thread(() -> { entered.countDown(); }, "daemon-thread");
        daemon.setDaemon(true);
        daemon.start();
        entered.await();
        System.out.println("Daemon flag: " + daemon.isDaemon() + "; daemon state: " + daemon.getState());
        System.out.println("Only user threads keep a JVM alive.");
    }
}
