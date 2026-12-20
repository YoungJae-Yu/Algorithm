import java.util.*;

class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nxt = new int[2 * edges.length];
        int[] to = new int[2 * edges.length];
        int c = 0;
        for (int[] e : edges) {
            to[c] = e[1]; nxt[c] = head[e[0]]; head[e[0]] = c++;
            to[c] = e[0]; nxt[c] = head[e[1]]; head[e[1]] = c++;
        }
        int[] parent = new int[n];
        int[] order = new int[n];
        parent[0] = -1;
        int sz = 0;
        order[sz++] = 0;
        for (int i = 0; i < sz; i++) {
            int u = order[i];
            for (int j = head[u]; j != -1; j = nxt[j]) {
                int v = to[j];
                if (v != parent[u]) {
                    parent[v] = u;
                    order[sz++] = v;
                }
            }
        }
        boolean[] need = new boolean[n];
        for (int i = 0; i < n; i++) need[i] = hasApple.get(i);
        int res = 0;
        for (int i = n - 1; i > 0; i--) {
            int u = order[i];
            if (need[u]) {
                res += 2;
                need[parent[u]] = true;
            }
        }
        return res;
    }
}