// Day 5 — 2027-01-01
// Run with JDK 11+: java Day005MirrorCode.java
public class Day005MirrorCode {
    // At the first mismatch, deleting either endpoint is the only way
    // to fix the unmatched part. Test both options without copying text.
    // O(n) time and O(1) extra space.
    static boolean canRepair(String code) {
        int left = 0;
        int right = code.length() - 1;
        while (left < right) {
            if (code.charAt(left) != code.charAt(right)) {
                return isMirror(code, left + 1, right)
                    || isMirror(code, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean isMirror(String code, int left, int right) {
        while (left < right) {
            if (code.charAt(left++) != code.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    private static void check(String code, boolean expected) {
        boolean actual = canRepair(code);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
        System.out.println("PASS length " + code.length() + " -> " + actual);
    }

    public static void main(String[] args) {
        check("ABXBA", true);
        check("ABXCA", false);
        check("XABBA", true);
        check("ABBAX", true);
        check("ABCA", true);
        check("A", true);
        check("AB", true);
        check("A".repeat(100_000), true);
        check("A".repeat(49_998) + "BCDE" + "A".repeat(49_998), false);
    }
}
