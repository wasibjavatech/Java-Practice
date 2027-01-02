import java.util.Arrays;

// Day 6 — 2027-01-02
// Run with JDK 11+: java Day006UniqueRoute.java
public class Day006UniqueRoute {
    // Keep the current block free of duplicates. When a station repeats,
    // skip its previous visit only if that visit is still inside the block.
    // O(n) time and O(1) extra space for the fixed 26-letter alphabet.
    static int longestRoute(String route) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int start = 0;
        int best = 0;
        for (int end = 0; end < route.length(); end++) {
            int station = route.charAt(end) - 'A';
            start = Math.max(start, last[station] + 1);
            last[station] = end;
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    private static void check(String route, int expected) {
        int actual = longestRoute(route);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
        System.out.println("PASS length " + route.length() + " -> " + actual);
    }

    public static void main(String[] args) {
        check("ABCADE", 5);
        check("ABBA", 2);
        check("AAAA", 1);
        check("Z", 1);
        check("ABCDE", 5);
        check("AABCDAB", 4);
        check("ABCDEFGHIJKLMNOPQRSTUVWXYZ", 26);
        check("AB".repeat(50_000), 2);
        check("A".repeat(99_974) + "ABCDEFGHIJKLMNOPQRSTUVWXYZ", 26);
    }
}
