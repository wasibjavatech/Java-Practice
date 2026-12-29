# Java placement practice

Practice original placement-style problems by topic. Company names describe the style of each exercise. The questions are not verified past exam papers.

## Start with arrays

| Challenge | What to practice | Reference program |
| --- | --- | --- |
| [Day 1 — Second-highest distinct score](01-arrays/2026-12-28-second-distinct-score.md) | Track two distinct values in one pass | [Day001SecondHighest.java](01-arrays/Day001SecondHighest.java) |
| [Day 2 — Compact a support queue](01-arrays/2026-12-29-compact-queue.md) | Move entries in place while preserving order | [Day002CompactQueue.java](01-arrays/Day002CompactQueue.java) |

[Browse all array exercises](01-arrays/)

## Run the examples

Install a JDK version 11 or newer. From the repository root, run either command in a terminal.

```sh
java 01-arrays/Day001SecondHighest.java
java 01-arrays/Day002CompactQueue.java
```

Each program runs six built-in checks without keyboard input. Day 1 prints the scores and result. Day 2 prints the queue size and active count, including a 100,000-slot test. A mismatch raises an `AssertionError`.
