import java.util.Arrays;

// Day 4 — 2026-12-31
// Run with JDK 11+: java Day004BalancedSplits.java
public class Day004BalancedSplits {
    // Move one change at a time from the right batch to the left.
    // Stop before the last item so both batches always have at least one entry.
    // O(n) time, O(1) extra space. Use long for both running totals.
    static int countBalancedSplits(int[] changes) {
        long right = 0;
        for (int change : changes) {
            right += change;
        }

        long left = 0;
        int count = 0;
        for (int i = 0; i < changes.length - 1; i++) {
            left += changes[i];
            right -= changes[i];
            if (left == right) {
                count++;
            }
        }
        return count;
    }

    private static void check(int[] changes, int expected) {
        int[] original = changes.clone();
        int actual = countBalancedSplits(changes);
        if (!Arrays.equals(original, changes)) {
            throw new AssertionError("Input changed");
        }
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
        String input = changes.length <= 10 ? Arrays.toString(changes)
                : changes.length + " copies of " + changes[0];
        System.out.println(input + " -> " + actual + " (expected " + expected + ")");
    }

    public static void main(String[] args) {
        check(new int[]{4, -2, 1, 3}, 1);
        check(new int[]{2, 0, 0, 2}, 3);
        check(new int[]{-3, 1, -2}, 1);
        check(new int[]{1, 2, 4}, 0);
        check(new int[]{0}, 0);
        check(new int[]{5, -5}, 0);
        check(new int[]{1, -1, 2, -2}, 1);
        int[] large = new int[100_000];
        check(large, 99_999);
        Arrays.fill(large, 1_000_000);
        check(large, 1);
        // An int sum of 65,536 copies of 65,536 would wrap to zero.
        int[] overflow = new int[65_538];
        Arrays.fill(overflow, 65_536);
        check(overflow, 1);
    }
}
