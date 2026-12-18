class Solution {
    private TreeNode res;
    private int maxDepth;

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        res = root;
        maxDepth = -1;
        dfs(root, 0);
        return res;
    }

    private int dfs(TreeNode node, int depth) {
        if (node == null) {
            return depth - 1;
        }
        int l = dfs(node.left, depth + 1);
        int r = dfs(node.right, depth + 1);
        int d = Math.max(l, r);
        if (d > maxDepth) {
            maxDepth = d;
        }
        if (l == maxDepth && r == maxDepth) {
            res = node;
        }
        return d;
    }
}