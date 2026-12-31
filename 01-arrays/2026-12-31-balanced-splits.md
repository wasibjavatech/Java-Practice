# Day 4 — Count balanced transaction splits

31 December 2026 · Arrays · Medium · Accenture-style original practice · 20 minutes

A payment service records transactions in order. A positive value is a credit, a negative value is a debit and zero is a transaction with no net change. Split the log into two non-empty consecutive batches without rearranging any entries.

How many positions give both batches the same net change? Count each gap between adjacent transactions at most once.

```java
static int countBalancedSplits(int[] changes)
```

The array has 1 to 100,000 entries. Each value is between -1,000,000 and 1,000,000 inclusive.

| Transactions | Expected count |
| --- | ---: |
| `[4, -2, 1, 3]` | 1 |
| `[2, 0, 0, 2]` | 3 |
| `[-3, 1, -2]` | 1 |
| `[1, 2, 4]` | 0 |
| `[0]` | 0 |
| `[5, -5]` | 0 |
| `[1, -1, 2, -2]` | 1 |

In the first example, the only valid split is `[4, -2, 1] | [3]`. Both sums are 3. In the second example, all three gaps work because moving a zero between batches leaves both sums unchanged.

Use O(n) time and O(1) extra space. Leave the input unchanged. Account for sums beyond the range of a Java `int` and for a log with no valid gap.

[Java reference program](Day004BalancedSplits.java)
