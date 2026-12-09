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