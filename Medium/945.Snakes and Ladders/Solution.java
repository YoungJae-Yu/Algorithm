class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;
        int[] dist = new int[target + 1];
        java.util.Arrays.fill(dist, -1);
        int[] queue = new int[target + 1];
        int head = 0, tail = 0;
        queue[tail++] = 1;
        dist[1] = 0;
        while (head < tail) {
            int cur = queue[head++];
            if (cur == target) return dist[cur];
            int max = Math.min(cur + 6, target);
            for (int next = cur + 1; next <= max; next++) {
                int idx = next - 1;
                int r = n - 1 - idx / n;
                int c = idx % n;
                if (((idx / n) & 1) == 1) c = n - 1 - c;
                int dest = board[r][c] != -1 ? board[r][c] : next;
                if (dist[dest] == -1) {
                    dist[dest] = dist[cur] + 1;
                    queue[tail++] = dest;
                }
            }
        }
        return dist[target];
    }
}