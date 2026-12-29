import java.util.Arrays;

// Day 2 — 2026-12-29
// Run with Java 11+: java Day002CompactQueue.java
public class Day002CompactQueue {
    // Write each active ID into the next free slot, then clear the tail.
    // The write index never passes the read index, so unread IDs stay intact.
    // O(n) time and O(1) extra space.
    static int compactQueue(int[] queue) {
        int active = 0;
        for (int id : queue) {
            if (id != 0) {
                queue[active++] = id;
            }
        }
        Arrays.fill(queue, active, queue.length, 0);
        return active;
    }

    private static void check(int[] queue, int[] expected, int count) {
        int actual = compactQueue(queue);
        if (actual != count || !Arrays.equals(queue, expected)) {
            throw new AssertionError("Wrong queue or count");
        }
        System.out.println(queue.length + " slots, " + actual + " active: PASS");
    }

    public static void main(String[] args) {
        check(new int[]{0, 42, 0, 17, 42}, new int[]{42, 17, 42, 0, 0}, 3);
        check(new int[]{0, 0}, new int[]{0, 0}, 0);
        check(new int[]{9, 3}, new int[]{9, 3}, 2);
        check(new int[]{0}, new int[]{0}, 0);
        check(new int[]{7}, new int[]{7}, 1);
        int[] large = new int[100_000];
        large[99_999] = 1_000_000;
        int[] expected = new int[100_000];
        expected[0] = 1_000_000;
        check(large, expected, 1);
    }
}
