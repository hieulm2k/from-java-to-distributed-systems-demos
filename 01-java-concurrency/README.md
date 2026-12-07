# Java Concurrency: From Threads to Thread Pools

Java 21/Maven demonstrations for *Engineering the Backend: From Java to Distributed Systems*.

## Run

```bash
mvn test
mvn -q exec:java -Dexec.mainClass=blog.concurrency.Demo01ThreadFundamentals
```

The remaining classes are `Demo02RaceCondition`, `Demo03MemoryVisibility`, `Demo04ThreadPoolExecutor`, `Demo05CompletableFuture`, `Demo06Deadlock`, and `Demo07VirtualThreads`. The exec plugin is intentionally not required: run any class from an IDE, or use `java -cp target/classes blog.concurrency.Demo02RaceCondition` after `mvn package`.

## What to observe

1. `start()` schedules a new thread; `run()` is an ordinary call. User threads keep the JVM alive, daemon threads do not.
2. `value++` is a read/modify/write race. Synchronization and `AtomicInteger` provide atomic updates; the unsafe result is timing-dependent.
3. Without `volatile`, a worker is not guaranteed to observe a flag write. It may appear to work, so the example is bounded and never used as a test oracle.
4. Demo 04 uses a bounded queue, named workers, `CallerRunsPolicy`, queue wait/execution timing, and graceful shutdown. Other policies include `AbortPolicy`, `DiscardPolicy`, and `DiscardOldestPolicy`.
5. `thenApply` transforms a result, `thenCompose` flattens an asynchronous follow-up, `thenCombine` joins two futures, and `allOf` waits for many. `orTimeout` completes the future exceptionally; it does not necessarily stop the underlying operation.
6. Demo 06 intentionally creates a deadlock using daemon threads and detects it with `ThreadMXBean`; production code should acquire multiple locks in a consistent order. Tests never create this deadlock.
7. Virtual threads make blocking tasks cheap, but downstream capacity still needs a `Semaphore`. The printed times are illustrative, workload-dependent measurements—not a benchmark.

## Mini-project

The in-memory `ConcurrentTaskProcessor` lives in the sibling `../mini-project` folder and is maintained as a separate Maven project.
