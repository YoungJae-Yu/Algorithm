class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[][] res = new int[m][n];
        int[] queue = new int[m * n];
        int head = 0, tail = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    queue[tail++] = i * n + j;
                } else {
                    res[i][j] = -1;
                }
            }
        }
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        while (head < tail) {
            int cur = queue[head++];
            int r = cur / n, c = cur % n;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && res[nr][nc] == -1) {
                    res[nr][nc] = res[r][c] + 1;
                    queue[tail++] = nr * n + nc;
                }
            }
        }
        return res;
    }
}