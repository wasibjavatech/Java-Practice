# Day 2 — Compact a support queue

29 December 2026 · Arrays · Easy · Infosys-style original practice · 15 minutes

A support queue stores a customer ID for each active request. A zero marks a cancelled request. Move all active requests to the front of the same array in their original order. Fill the remaining slots with zeros and return the number of active requests.

```java
static int compactQueue(int[] queue)
```

The array contains 1 to 100,000 entries. Each entry is between 0 and 1,000,000 inclusive. A customer can have multiple requests.

| Input | Array after the call | Return value |
| --- | --- | ---: |
| `[0, 42, 0, 17, 42]` | `[42, 17, 42, 0, 0]` | 3 |
| `[0, 0]` | `[0, 0]` | 0 |
| `[9, 3]` | `[9, 3]` | 2 |
| `[0]` | `[0]` | 0 |
| `[7]` | `[7]` | 1 |

In the first example, customer 42 has two requests. The request from customer 17 must stay between them.

Use O(n) time and O(1) extra space.

[Java reference program](Day002CompactQueue.java)
