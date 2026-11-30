# 914. Random Point in Non-overlapping Rectangles

https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/

You are given an array of non-overlapping axis-aligned rectangles rects where rects[i] = [ai, bi, xi, yi] indicates that (ai, bi) is the bottom-left corner point of the ith rectangle and (xi, yi) is the top-right corner point of the ith rectangle. Design an algorithm to pick a random integer point inside the space covered by one of the given rectangles. A point on the perimeter of a rectangle is included in the space covered by the rectangle.

Any integer point inside the space covered by one of the given rectangles should be equally likely to be returned.

Note that an integer point is a point that has integer coordinates.

Implement the Solution class:

	Solution(int[][] rects) Initializes the object with the given rectangles rects.
	int[] pick() Returns a random integer point [u, v] inside the space covered by one of the given rectangles.

 
Example 1:

Input
[&quot;Solution&quot;, &quot;pick&quot;, &quot;pick&quot;, &quot;pick&quot;, &quot;pick&quot;, &quot;pick&quot;]
[[[[-2, -2, 1, 1], [2, 2, 4, 6]]], [], [], [], [], []]
Output
[null, [1, -2], [1, -1], [-1, -2], [-2, -2], [0, 0]]

Explanation
Solution solution = new Solution([[-2, -2, 1, 1], [2, 2, 4, 6]]);
solution.pick(); // return [1, -2]
solution.pick(); // return [1, -1]
solution.pick(); // return [-1, -2]
solution.pick(); // return [-2, -2]
solution.pick(); // return [0, 0]

 
Constraints:

	1 <= rects.length <= 100
	rects[i].length == 4
	-109 <= ai < xi <= 109
	-109 <= bi < yi <= 109
	xi - ai <= 2000
	yi - bi <= 2000
	All the rectangles do not overlap.
	At most 104 calls will be made to pick.

```java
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
```
