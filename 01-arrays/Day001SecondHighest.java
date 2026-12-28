import java.util.Arrays;

// Day 1 (2026-12-28) - Second-highest distinct score
// Run with Java 11 or later: java Day001SecondHighest.java
public class Day001SecondHighest {
    // One pass, O(n) time and O(1) extra space.
    static int secondHighest(int[] scores) {
        // Scores are non-negative, so -1 means no score yet.
        int highest = -1;
        int second = -1;
        for (int score : scores) {
            if (score > highest) {
                second = highest;
                highest = score;
            } else if (score < highest && score > second) {
                second = score;
            }
        }
        return second;
    }

    private static void check(int[] scores, int expected) {
        int actual = secondHighest(scores);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
        System.out.println(Arrays.toString(scores) + " -> " + actual);
    }

    public static void main(String[] args) {
        check(new int[]{72, 95, 95, 81, 68}, 81);
        check(new int[]{50, 50, 50}, -1);
        check(new int[]{0, 7}, 0);
        check(new int[]{90}, -1);
        check(new int[]{1_000_000, 0, 1_000_000}, 0);
        check(new int[]{3, 7, 9, 9}, 7);
    }
}
