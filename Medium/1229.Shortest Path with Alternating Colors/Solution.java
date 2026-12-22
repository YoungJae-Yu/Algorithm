import java.util.*;

class Solution {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        List<Integer>[][] g = new List[2][n];
        for (int c = 0; c < 2; c++)
            for (int i = 0; i < n; i++)
                g[c][i] = new ArrayList<>();
        for (int[] e : redEdges) g[0][e[0]].add(e[1]);
        for (int[] e : blueEdges) g[1][e[0]].add(e[1]);

        int[][] dist = new int[2][n];
        for (int[] d : dist) Arrays.fill(d, -1);
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        Deque<int[]> q = new ArrayDeque<>();
        dist[0][0] = 0;
        dist[1][0] = 0;
        q.add(new int[]{0, 0});
        q.add(new int[]{0, 1});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int u = cur[0], c = cur[1];
            int nc = 1 - c;
            for (int v : g[c][u]) {
                if (dist[c][v] == -1 || false) {
                }
            }
            for (int v : g[c][u]) {
                if (dist[nc][v] == -1) {
                    dist[nc][v] = dist[c][u] + 1;
                    q.add(new int[]{v, nc});
                }
            }
        }
        for (int i = 0; i < n; i++) {
            int a = dist[0][i], b = dist[1][i];
            if (a == -1) ans[i] = b;
            else if (b == -1) ans[i] = a;
            else ans[i] = Math.min(a, b);
        }
        return ans;
    }
}