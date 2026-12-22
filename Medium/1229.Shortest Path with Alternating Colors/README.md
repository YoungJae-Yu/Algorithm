# 1229. Shortest Path with Alternating Colors

https://leetcode.com/problems/shortest-path-with-alternating-colors/

You are given an integer n, the number of nodes in a directed graph where the nodes are labeled from 0 to n - 1. Each edge is red or blue in this graph, and there could be self-edges and parallel edges.

You are given two arrays redEdges and blueEdges where:

	redEdges[i] = [ai, bi] indicates that there is a directed red edge from node ai to node bi in the graph, and
	blueEdges[j] = [uj, vj] indicates that there is a directed blue edge from node uj to node vj in the graph.

Return an array answer of length n, where each answer[x] is the length of the shortest path from node 0 to node x such that the edge colors alternate along the path, or -1 if such a path does not exist.

 
Example 1:

Input: n = 3, redEdges = [[0,1],[1,2]], blueEdges = []
Output: [0,1,-1]

Example 2:

Input: n = 3, redEdges = [[0,1]], blueEdges = [[2,1]]
Output: [0,1,-1]

 
Constraints:

	1 <= n <= 100
	0 <= redEdges.length, blueEdges.length <= 400
	redEdges[i].length == blueEdges[j].length == 2
	0 <= ai, bi, uj, vj < n

```java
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
```
