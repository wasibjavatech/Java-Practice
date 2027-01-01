# Day 5 — Repair a mirror code

1 January 2027 · Strings · Medium · Capgemini-style original practice · 20 minutes

A warehouse uses labels that read the same forwards and backwards. A scanner may insert one extra letter anywhere in a label. Return `true` if the scanned code is already a palindrome or can become one by deleting a single letter. Keep the remaining letters in their original order.

```java
static boolean canRepair(String code)
```

The code contains 1 to 100,000 uppercase English letters (A–Z).

| Input | Expected result | Reason |
| --- | --- | --- |
| `"ABXBA"` | `true` | Already a palindrome |
| `"ABXCA"` | `false` | No single deletion works |
| `"XABBA"` | `true` | Remove the first letter |
| `"ABBAX"` | `true` | Remove the last letter |
| `"ABCA"` | `true` | Remove B or C |
| `"A"` | `true` | One letter reads the same both ways |
| `"AB"` | `true` | Either deletion leaves one letter |

For `"ABXCA"`, the outer letters match, but removing any one letter from `"BXC"` leaves two different letters.

Use O(n) time and O(1) extra space.

[Java reference program](Day005MirrorCode.java)
