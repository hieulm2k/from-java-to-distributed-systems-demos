package blog.concurrency;

import java.time.Duration;
import java.util.concurrent.*;

public final class Demo05CompletableFuture {
    private Demo05CompletableFuture() { }
    static String service(String name, long millis) { try { Thread.sleep(millis); return name; } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); } }

    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        try {
            long start = System.nanoTime();
            CompletableFuture<String> a = CompletableFuture.supplyAsync(() -> service("A", 100), executor);
            CompletableFuture<String> b = CompletableFuture.supplyAsync(() -> service("B", 100), executor);
            System.out.println("thenCombine=" + a.thenCombine(b, (x, y) -> x + y).join() + ", concurrentMs=" + Duration.ofNanos(System.nanoTime() - start).toMillis());
            System.out.println("thenApply=" + a.thenApply(String::toLowerCase).join());
            System.out.println("thenCompose=" + a.thenCompose(x -> CompletableFuture.supplyAsync(() -> x + "-next", executor)).join());
            System.out.println("allOf=" + CompletableFuture.allOf(a, b).thenApply(v -> "done").join());
            System.out.println("exception=" + CompletableFuture.<String>supplyAsync(() -> { throw new IllegalArgumentException("boom"); }, executor).exceptionally(ex -> "fallback").join());
            System.out.println("timeout=" + CompletableFuture.supplyAsync(() -> service("slow", 500), executor).orTimeout(50, TimeUnit.MILLISECONDS).exceptionally(ex -> "timed out").join());
            System.out.println("A timeout completes the future; it does not necessarily interrupt the underlying operation.");
        } finally { executor.shutdown(); executor.awaitTermination(2, TimeUnit.SECONDS); }
    }
}
