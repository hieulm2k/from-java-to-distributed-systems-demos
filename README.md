# From Java to Distributed Systems

A hands-on engineering knowledge base accompanying the **From Java to Distributed Systems** technical blog series. This repository explores Java, backend engineering, distributed systems, reliability, performance, and technical leadership through focused, reproducible demonstrations.

## Goals

- Explain engineering concepts through small, runnable examples.
- Explore failure modes and trade-offs, not just happy paths.
- Verify behavior through tests and reproducible experiments.
- Build a long-term reference for backend and distributed systems engineers.

This is an educational repository, not the ReliPay application. ReliPay is maintained separately and evolves through its own milestones.

## Repository structure

```text
.
├── README.md
├── AGENTS.md
├── 01-java-concurrency/
├── 02-java-memory-model/       # planned
└── ...                       # added incrementally
```

Each blog has its own numbered, kebab-case directory. The structure inside each directory is chosen to suit its examples. Existing demonstrations are preserved.

## Roadmap

### Stage 1 — Backend & Java Engineering Foundations

| # | Topic | Directory | Status |
|---|---|---|---|
| 01 | Java Concurrency: From Threads to Thread Pools | [`01-java-concurrency/`](01-java-concurrency/) | Implemented; verification pending |
| 02 | Java Memory Model & JVM Memory | `02-java-memory-model/` | Planned |
| 03 | JVM Performance: GC, JIT & Profiling | `03-jvm-performance/` | Planned |
| 04 | Spring Transactions & Database Access | `04-spring-transactions/` | Planned |
| 05 | Database Indexing & Query Optimization | `05-database-indexing/` | Planned |
| 06 | API Design & Backend Architecture | `06-api-design/` | Planned |

### Stage 2 — Distributed Systems & Messaging

| # | Topic | Directory | Status |
|---|---|---|---|
| 07 | Distributed Systems Fundamentals | `07-distributed-systems/` | Planned |
| 08 | Synchronous vs Asynchronous Communication | `08-sync-vs-async/` | Planned |
| 09 | Apache Kafka Architecture & Core Concepts | `09-apache-kafka/` | Planned |
| 10 | Message Delivery Semantics & Idempotency | `10-delivery-semantics/` | Planned |
| 11 | Retry, Dead Letter Queue & Message Ordering | `11-retry-dlq-ordering/` | Planned |
| 12 | Transactional Outbox & Change Data Capture (CDC) | `12-transactional-outbox/` | Planned |
| 13 | Saga Pattern & Distributed Transactions | `13-saga-pattern/` | Planned |

### Stage 3 — Data Systems, Consistency & Reliability

| # | Topic | Directory | Status |
|---|---|---|---|
| 14 | Database Internals: B-Tree, LSM-Tree & WAL | `14-database-internals/` | Planned |
| 15 | MVCC, Locking & Transaction Isolation | `15-mvcc-locking-isolation/` | Planned |
| 16 | Replication, Sharding & Partitioning | `16-replication-sharding/` | Planned |
| 17 | Consistency Models & CAP Theorem | `17-consistency-cap/` | Planned |
| 18 | Distributed Locks & Coordination | `18-distributed-locks/` | Planned |
| 19 | Fault Tolerance & Resilience Patterns | `19-fault-tolerance/` | Planned |

### Stage 4 — Performance, Observability & Cloud-native

| # | Topic | Directory | Status |
|---|---|---|---|
| 20 | Performance Engineering: Latency, Throughput & Capacity | `20-performance-engineering/` | Planned |
| 21 | Observability: Logs, Metrics & Traces | `21-observability/` | Planned |
| 22 | Docker & Kubernetes Fundamentals | `22-docker-kubernetes/` | Planned |
| 23 | Production Reliability & SRE | `23-production-reliability/` | Planned |

### Stage 5 — System Design & Engineering Influence

| # | Topic | Directory | Status |
|---|---|---|---|
| 24 | System Design: A Repeatable Framework | `24-system-design/` | Planned |
| 25 | Monolith, Modular Monolith & Microservices | `25-architecture-styles/` | Planned |
| 26 | Architecture Trade-offs & Decision Records | `26-architecture-tradeoffs/` | Planned |
| 27 | Designing for Scale & Multi-region | `27-scale-multi-region/` | Planned |
| 28 | Staff Engineer: Technical Leadership & Influence | `28-technical-leadership/` | Planned |

## Blog 01 — Java Concurrency

Seven demonstrations have been reported as implemented:

1. Thread Fundamentals
2. Race Condition
3. Memory Visibility
4. ThreadPoolExecutor
5. CompletableFuture
6. Deadlock
7. Virtual Threads

See the topic directory for actual source layout and run instructions. Test results have not yet been independently verified in this overview.

## Getting started

Java 21 is the default baseline for new Java examples. Maven and JUnit 5 are preferred; individual topics may require additional tools such as Docker, PostgreSQL, or Kafka. Follow the prerequisites and commands in each topic README. Do not assume a root Maven build exists.

```bash
cd 01-java-concurrency
```

If the topic contains a Maven project, run `mvn test` from the directory containing its `pom.xml`, or use its Maven wrapper if supplied. Consult the topic README for individual demo commands.

## Engineering standards

Examples should be small, independently runnable, documented, and bounded in resource usage. Intentional failures belong in isolated demonstrations. Measurements must include environment details and limitations. Architecture-oriented topics may use executable simulations, diagrams, or decision records where code would add little value.

## Development workflow

For each blog, Codex receives a dedicated demo specification, inspects the repository, creates the new topic directory, implements and verifies the examples, and updates documentation. The maintainer reviews the changes before committing and publishing. See [AGENTS.md](AGENTS.md) for implementation rules.

## Blog series

Technical articles are published in Vietnamese. Source code, identifiers, and repository documentation use English. Article links may be added as posts are published.
