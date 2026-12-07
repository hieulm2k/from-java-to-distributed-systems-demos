package blog.concurrency;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.CountDownLatch;

public final class Demo06Deadlock {
    private Demo06Deadlock() { }
    public static void main(String[] args) throws Exception {
        Object first = new Object(), second = new Object();
        CountDownLatch locked = new CountDownLatch(2);
        Thread one = new Thread(() -> lockInOrder(first, second, locked), "deadlock-one");
        Thread two = new Thread(() -> lockInOrder(second, first, locked), "deadlock-two");
        one.setDaemon(true);
        two.setDaemon(true);
        one.start(); two.start(); locked.await();
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();
        long[] ids = bean.findDeadlockedThreads();
        System.out.println("Detected deadlock: " + (ids != null));
        one.interrupt(); two.interrupt(); // intrinsic locks cannot be interrupted; isolate this demo in its own JVM.
        System.out.println("Demo intentionally leaves only daemon deadlock threads behind.");
    }
    private static void lockInOrder(Object a, Object b, CountDownLatch locked) {
        synchronized (a) {
            locked.countDown();
            try { locked.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            synchronized (b) { }
        }
    }
    static void consistentLocking(Object a, Object b, Runnable action) { synchronized (a) { synchronized (b) { action.run(); } } }
}
