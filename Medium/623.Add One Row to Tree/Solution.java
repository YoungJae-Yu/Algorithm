import java.util.*;

class Solution {
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if (depth == 1) {
            return new TreeNode(val, root, null);
        }
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        for (int d = 1; d < depth - 1; d++) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode n = queue.poll();
                if (n.left != null) queue.add(n.left);
                if (n.right != null) queue.add(n.right);
            }
        }
        for (TreeNode n : queue) {
            n.left = new TreeNode(val, n.left, null);
            n.right = new TreeNode(val, null, n.right);
        }
        return root;
    }
}