import java.util.*;

class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> res = new ArrayList<>();
        if (n == 1) {
            res.add(0);
            return res;
        }
        int[] deg = new int[n];
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nxt = new int[2 * edges.length];
        int[] to = new int[2 * edges.length];
        int c = 0;
        for (int[] e : edges) {
            deg[e[0]]++;
            deg[e[1]]++;
            to[c] = e[1]; nxt[c] = head[e[0]]; head[e[0]] = c++;
            to[c] = e[0]; nxt[c] = head[e[1]]; head[e[1]] = c++;
        }
        int[] queue = new int[n];
        int qs = 0, qe = 0;
        for (int i = 0; i < n; i++) {
            if (deg[i] == 1) queue[qe++] = i;
        }
        int remaining = n;
        while (remaining > 2) {
            int size = qe - qs;
            remaining -= size;
            for (int k = 0; k < size; k++) {
                int u = queue[qs++];
                for (int j = head[u]; j != -1; j = nxt[j]) {
                    int v = to[j];
                    if (--deg[v] == 1) queue[qe++] = v;
                }
            }
        }
        for (int i = qs; i < qe; i++) res.add(queue[i]);
        return res;
    }
}