# 310. Minimum Height Trees

https://leetcode.com/problems/minimum-height-trees/

A tree is an undirected graph in which any two vertices are connected by exactly one path. In other words, any connected graph without simple cycles is a tree.

Given a tree of n nodes labelled from 0 to n - 1, and an array of n - 1 edges where edges[i] = [ai, bi] indicates that there is an undirected edge between the two nodes ai and bi in the tree, you can choose any node of the tree as the root. When you select a node x as the root, the result tree has height h. Among all possible rooted trees, those with minimum height (i.e. min(h))  are called minimum height trees (MHTs).

Return a list of all MHTs&#39; root labels. You can return the answer in any order.

The height of a rooted tree is the number of edges on the longest downward path between the root and a leaf.

 
Example 1:

Input: n = 4, edges = [[1,0],[1,2],[1,3]]
Output: [1]
Explanation: As shown, the height of the tree is 1 when the root is the node with label 1 which is the only MHT.

Example 2:

Input: n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
Output: [3,4]

 
Constraints:

	1 <= n <= 2 * 104
	edges.length == n - 1
	0 <= ai, bi < n
	ai != bi
	All the pairs (ai, bi) are distinct.
	The given input is guaranteed to be a tree and there will be no repeated edges.

```java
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
```
