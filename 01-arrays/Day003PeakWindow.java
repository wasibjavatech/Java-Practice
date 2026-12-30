import java.util.Arrays;

// Day 3 — 2026-12-30
// Run with JDK 11+: java Day003PeakWindow.java
public class Day003PeakWindow {
    // Slide a fixed-size window by removing the outgoing minute and adding
    // the incoming minute. Strict improvement keeps the earliest tie.
    // O(n) time, O(1) extra space. A window sum can exceed Integer.MAX_VALUE.
    static int peakStart(int[] calls, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += calls[i];
        }
        long best = sum;
        int start = 0;
        for (int i = k; i < calls.length; i++) {
            sum -= calls[i - k];
            sum += calls[i];
            if (sum > best) {
                best = sum;
                start = i - k + 1;
            }
        }
        return start;
    }

    private static void check(int[] calls, int k, int expected) {
        int actual = peakStart(calls, k);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
        System.out.println("PASS: k=" + k + ", start=" + actual);
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 1, 9, 3}, 2, 3);
        check(new int[]{4, 1, 4, 1}, 2, 0);
        check(new int[]{2, 8, 8}, 1, 1);
        check(new int[]{5, 0, 6}, 3, 0);
        check(new int[]{0}, 1, 0);
        check(new int[]{0, 0, 0}, 2, 0);
        int[] large = new int[100_000];
        Arrays.fill(large, 1_000_000);
        large[0] = 0;
        check(large, 2148, 1);
    }
}
