import java.util.*;

class Solution {
    private final int[][] rects;
    private final long[] prefix;
    private final Random rnd = new Random();

    public Solution(int[][] rects) {
        this.rects = rects;
        prefix = new long[rects.length];
        long sum = 0;
        for (int i = 0; i < rects.length; i++) {
            sum += (long) (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
            prefix[i] = sum;
        }
    }

    public int[] pick() {
        long total = prefix[prefix.length - 1];
        long r = (long) (rnd.nextDouble() * total);
        if (r >= total) r = total - 1;
        int lo = 0, hi = prefix.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (prefix[mid] > r) hi = mid;
            else lo = mid + 1;
        }
        int[] rc = rects[lo];
        long before = lo == 0 ? 0 : prefix[lo - 1];
        long off = r - before;
        long w = rc[2] - rc[0] + 1;
        return new int[]{(int) (rc[0] + off % w), (int) (rc[1] + off / w)};
    }
}