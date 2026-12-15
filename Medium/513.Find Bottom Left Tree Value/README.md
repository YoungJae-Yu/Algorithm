# 513. Find Bottom Left Tree Value

https://leetcode.com/problems/find-bottom-left-tree-value/

You are given the root of a binary tree.

Return the leftmost value in the last row of the tree.

 
Example 1:

Input: root = [2,1,3]
Output: 1
Explanation: The last row is [1,3], so the leftmost value is 1.

Example 2:

Input: root = [1,2,3,4,null,5,6,null,null,7]
Output: 7
Explanation: The last row contains only the node 7.

 
Constraints:

	The number of nodes in the tree is in the range [1, 104].
	-231 <= Node.val <= 231 - 1

```java
import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        int res = root.val;
        while (!q.isEmpty()) {
            int n = q.size();
            for (int i = 0; i < n; i++) {
                TreeNode node = q.poll();
                if (i == 0) res = node.val;
                if (node.left != null) q.add(node.left);
                if (node.right != null) q.add(node.right);
            }
        }
        return res;
    }
}
```
