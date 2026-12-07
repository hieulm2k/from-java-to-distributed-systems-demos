package blog.concurrency;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntSupplier;

public final class Demo02RaceCondition {
    private Demo02RaceCondition() { }

    static final class UnsafeCounter {
        private int value;
        void increment() { value++; }
        int value() { return value; }
    }

    static final class SynchronizedCounter {
        private int value;
        synchronized void increment() { value++; }
        synchronized int value() { return value; }
    }

    static int run(Runnable increment, IntSupplier value, int threads, int increments) throws InterruptedException {
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch go = new CountDownLatch(1);
        Thread[] workers = new Thread[threads];
        for (int workerIndex = 0; workerIndex < threads; workerIndex++) {
            workers[workerIndex] = new Thread(() -> {
                ready.countDown();
                try { go.await(); for (int i = 0; i < increments; i++) increment.run(); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
            workers[workerIndex].start();
        }
        ready.await();
        go.countDown();
        for (Thread thread : workers) thread.join();
        return value.getAsInt();
    }

    public static void main(String[] args) throws InterruptedException {
        int expected = 8 * 100_000;
        UnsafeCounter unsafe = new UnsafeCounter();
        SynchronizedCounter safe = new SynchronizedCounter();
        AtomicInteger atomic = new AtomicInteger();
        System.out.println("Unsafe:       " + run(unsafe::increment, unsafe::value, 8, 100_000) + " / " + expected);
        System.out.println("Synchronized: " + run(safe::increment, safe::value, 8, 100_000));
        System.out.println("Atomic:       " + run(atomic::incrementAndGet, atomic::get, 8, 100_000));
    }
}
