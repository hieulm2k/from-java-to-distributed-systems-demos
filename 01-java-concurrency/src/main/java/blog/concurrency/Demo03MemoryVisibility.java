package blog.concurrency;

import java.util.concurrent.CountDownLatch;

public final class Demo03MemoryVisibility {
    private Demo03MemoryVisibility() { }

    static final class Flag { boolean value; }
    static final class VolatileFlag { volatile boolean value; }

    static long volatileRun() throws InterruptedException {
        VolatileFlag flag = new VolatileFlag();
        CountDownLatch started = new CountDownLatch(1);
        Thread thread = new Thread(() -> { started.countDown(); while (!flag.value) Thread.onSpinWait(); });
        thread.start(); started.await(); flag.value = true; thread.join(1_000);
        if (thread.isAlive()) throw new IllegalStateException("volatile worker did not stop");
        return 1;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Volatile worker stopped: " + (volatileRun() == 1));
        System.out.println("A non-volatile flag has no guaranteed visibility; this bounded sample uses a timeout.");
        Flag flag = new Flag();
        CountDownLatch started = new CountDownLatch(1);
        Thread worker = new Thread(() -> { started.countDown(); while (!flag.value) Thread.onSpinWait(); });
        worker.setDaemon(true);
        worker.start(); started.await(); flag.value = true;
        worker.join(100);
        if (worker.isAlive()) worker.interrupt();
        System.out.println("Non-volatile observation completed: " + !worker.isAlive());
    }
}
