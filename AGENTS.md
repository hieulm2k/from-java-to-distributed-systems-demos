# AGENTS.md — Engineering Demos

## 1. Purpose and scope

This repository contains independent educational demonstrations for the **From Java to Distributed Systems** series. It is not the ReliPay application repository. Never implement ReliPay milestones here or introduce dependencies on that repository.

The maintainer supplies a separate demo specification for each blog. Implement only the requested topic; do not generate future topics proactively.

## 2. Before editing

- Read this file, the root README, the current task specification, and any applicable nested instructions.
- Inspect the actual directory structure, build files, existing conventions, and `git status` before changing anything.
- Preserve existing user changes and all seven existing Blog 01 demos. Do not reorganize or rewrite them merely to match a new convention.
- If a requirement conflicts with the repository state, report the conflict and ask for clarification when it prevents safe implementation.

## 3. Directory conventions

Use one top-level directory per blog: `NN-topic-name/`, with a two-digit number and kebab-case topic slug. For example, Blog 02 uses `02-java-memory-model/`.

Each topic must be independently runnable without importing source code from previous topics. Do not create a shared framework or root multi-module build unless explicitly requested. Reuse patterns, not cross-topic runtime dependencies.

For new Java topics, prefer the following layout when suitable:

```text
02-java-memory-model/
├── README.md
├── pom.xml
├── src/main/java/
└── src/test/java/
```

Adapt this layout for multi-process experiments, infrastructure examples, or design-oriented topics. Do not create empty placeholder directories for future blogs.

## 4. Implementation standards

- Default to Java 21, Maven, and JUnit 5 for new Java topics; follow explicit task requirements or existing compatible conventions.
- Use English for code, identifiers, comments, and documentation.
- Prefer standard library features and minimal dependencies. Pin dependency and container versions; explain nontrivial additions.
- Keep each example focused on a concept and provide an independent entry point or documented execution command.
- Use clear names and explain why the behavior occurs, not just what the code does.
- Include both incorrect and corrected variants when educationally useful. Clearly label intentionally unsafe code.
- Do not introduce production abstractions, frameworks, services, or infrastructure without an educational reason.
- Do not force application code into architecture or leadership topics when a simulation or documented experiment is more useful.

## 5. Safety and reproducibility

- Bound thread counts, queue sizes, execution times, memory allocations, retries, and generated data.
- Close executors, clients, connections, and other resources. Ensure processes and tests terminate.
- Isolate intentional deadlocks, hangs, crashes, and memory-pressure experiments in bounded subprocesses or opt-in demonstrations with documented limits and cleanup.
- Use latches, barriers, or other explicit coordination for deterministic concurrency tests; do not rely on arbitrary sleeps for correctness.
- Distinguish guaranteed behavior from possible behavior. A race or visibility failure may not reproduce on every JVM or machine.
- Use local or disposable infrastructure and synthetic data. Never require real credentials, production endpoints, or paid cloud resources by default.
- Never commit secrets, build output, heap dumps, or large generated artifacts. Avoid destructive commands and unrelated changes.

## 6. Testing and evidence

- Add automated tests for deterministic claims and corrected implementations.
- Do not write flaky tests that require a race, reordering, or visibility failure to occur. Use controlled interleavings or documented stress experiments where appropriate.
- Apply timeouts and cleanup to concurrency and integration tests.
- Run the topic's build and tests, plus relevant regression checks if shared configuration changes.
- Report exact commands, actual outcomes, failures, and skipped checks. If tools or dependencies are unavailable, explain the blocker; never fabricate results.
- For performance experiments, document JDK, hardware/OS, workload, configuration, warm-up, measurement method, and limitations. Do not present illustrative numbers as measured results.

## 7. Topic README requirements

Every new topic directory must include a README with:

1. Topic title and learning objectives.
2. Prerequisites and tool versions.
3. Demo inventory mapping each example to its concept and source location.
4. Exact build, test, and run commands.
5. Expected behavior, with nondeterministic outcomes explicitly identified.
6. Explanation of mechanisms, trade-offs, and limitations.
7. Actual verification results when available, clearly distinguished from expected output.
8. Setup and cleanup instructions for external dependencies, if any.
9. Relevant official references and the article URL if supplied by the maintainer.

Update the root README roadmap status only to reflect verified facts. Use implemented, verified, partial, or planned status as appropriate. Never invent article URLs.

## 8. Change boundaries and Git

Keep changes scoped to the current topic and necessary root documentation. Avoid modifying earlier topics unless required by the task; explain any such changes. Do not commit, push, tag, rewrite history, or publish content unless explicitly authorized. Leave changes ready for maintainer review.

## 9. Definition of done

- The requested topic directory and demos exist.
- Examples match the blog specification and are independently runnable.
- Deterministic behaviors have appropriate tests.
- Intentional failure experiments are safely bounded.
- Documentation contains reproducible commands and honest limitations.
- Relevant tests have been attempted and actual results reported.
- Existing topics and unrelated user changes remain intact.

If any item cannot be completed, report it rather than marking the task fully complete.

## 10. Final report format

Return a concise implementation report containing:

- Summary and topic directory.
- Files created or changed.
- Demo inventory and concept coverage.
- Commands executed and actual test/experiment results.
- Design decisions, limitations, and blockers.
- Any changes outside the requested topic and their justification.
- Suggested maintainer review points.

The maintainer performs the final review and Git publishing. Do not require a separate ChatGPT review or quiz.
