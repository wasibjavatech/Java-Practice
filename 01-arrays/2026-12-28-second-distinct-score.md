# Day 1 — Second-highest distinct score

28 December 2026 · Arrays · Easy · TCS-style original practice · 15 minutes

A placement test ranks candidates by distinct scores. Everyone tied at the top shares first place. Write a Java method that returns the second-highest distinct score, or -1 if there is no second rank.

```java
static int secondHighest(int[] scores)
```

The array contains 1 to 100,000 scores. Each score is between 0 and 1,000,000 inclusive.

| Input | Expected result |
| --- | ---: |
| `[72, 95, 95, 81, 68]` | 81 |
| `[50, 50, 50]` | -1 |
| `[0, 7]` | 0 |
| `[90]` | -1 |

For the first example, both candidates who scored 95 share first place. The next distinct score is 81.

Use one pass and O(1) extra space. Do not sort or modify the input array.
