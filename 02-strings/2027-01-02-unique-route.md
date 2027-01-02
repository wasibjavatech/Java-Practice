# Day 6 — Longest route without a repeat

2 January 2027 · Strings · Medium · Cognizant-style original practice · 20 minutes

A shuttle records each station visit as one uppercase letter. Find the length of the longest **consecutive** block of visits in which every station appears only once. You cannot skip visits inside the block.

```java
static int longestRoute(String route)
```

The route contains 1 to 100,000 uppercase English letters (A–Z).

| Input | Expected length | One longest block |
| --- | ---: | --- |
| `"ABCADE"` | 5 | `BCADE` |
| `"ABBA"` | 2 | `AB` |
| `"AAAA"` | 1 | `A` |
| `"Z"` | 1 | `Z` |
| `"ABCDE"` | 5 | `ABCDE` |
| `"AABCDAB"` | 4 | `ABCD` |

In `"ABBA"`, both three-letter blocks contain two visits to B. The final A can pair with the second B, but it cannot extend that block to three distinct stations.

Use O(n) time and O(1) extra space for the fixed alphabet.

[Java reference program](Day006UniqueRoute.java)
