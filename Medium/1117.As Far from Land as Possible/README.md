# 1117. As Far from Land as Possible

https://leetcode.com/problems/as-far-from-land-as-possible/

Given an n x n grid containing only values 0 and 1, where 0 represents water and 1 represents land, find a water cell such that its distance to the nearest land cell is maximized, and return the distance. If no land or water exists in the grid, return -1.

The distance used in this problem is the Manhattan distance: the distance between two cells (x0, y0) and (x1, y1) is |x0 - x1| + |y0 - y1|.

 
Example 1:

Input: grid = [[1,0,1],[0,0,0],[1,0,1]]
Output: 2
Explanation: The cell (1, 1) is as far as possible from all the land with distance 2.

Example 2:

Input: grid = [[1,0,0],[0,0,0],[0,0,0]]
Output: 4
Explanation: The cell (2, 2) is as far as possible from all the land with distance 4.

 
Constraints:

	n == grid.length
	n == grid[i].length
	1 <= n <= 100
	grid[i][j] is 0 or 1

```java
class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int[] queue = new int[n * n];
        int head = 0, tail = 0;
        boolean[][] seen = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    queue[tail++] = i * n + j;
                    seen[i][j] = true;
                }
            }
        }
        if (tail == 0 || tail == n * n) return -1;
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        int dist = -1;
        while (head < tail) {
            int size = tail - head;
            dist++;
            while (size-- > 0) {
                int cur = queue[head++];
                int x = cur / n, y = cur % n;
                for (int d = 0; d < 4; d++) {
                    int nx = x + dx[d], ny = y + dy[d];
                    if (nx >= 0 && ny >= 0 && nx < n && ny < n && !seen[nx][ny]) {
                        seen[nx][ny] = true;
                        queue[tail++] = nx * n + ny;
                    }
                }
            }
        }
        return dist;
    }
}
```
