# Day 3 — Find the busiest call window

30 December 2026 · Arrays · Medium · Wipro-style original practice · 20 minutes

A service tracks incoming API calls each minute. Find the **zero-based starting index** of the busiest block of exactly `k` consecutive minutes. Compare blocks by their total calls. If several blocks tie, return the earliest start.

```java
static int peakStart(int[] calls, int k)
```

The array contains 1 to 100,000 entries. Each count is between 0 and 1,000,000 inclusive. The window size satisfies `1 <= k <= calls.length`.

| Calls | k | Expected index |
| --- | ---: | ---: |
| `[2, 7, 1, 9, 3]` | 2 | 3 |
| `[4, 1, 4, 1]` | 2 | 0 |
| `[2, 8, 8]` | 1 | 1 |
| `[5, 0, 6]` | 3 | 0 |
| `[0]` | 1 | 0 |

In the first example the totals are 9, 8, 10 and 12. The winning block starts at index 3 and contains 9 and 3 calls.

Use O(n) time and O(1) extra space. Leave the array unchanged. Make sure large totals cannot overflow.

[Java reference program](Day003PeakWindow.java)
