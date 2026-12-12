
//solution from chatgpt after i formulated the solution plan

class Solution {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        List<TreeNode> pathP = new ArrayList<>();
        List<TreeNode> pathQ = new ArrayList<>();

        // Find path from root to p
        dfs(root, p, pathP);

        // Find path from root to q
        dfs(root, q, pathQ);

        // Find the last common node
        TreeNode lca = null;

        for (int i = 0; i < Math.min(pathP.size(), pathQ.size()); i++) {

            if (pathP.get(i) == pathQ.get(i)) {
                lca = pathP.get(i);
            } else {
                break;
            }
        }

        return lca;
    }

    private boolean dfs(TreeNode root, TreeNode target, List<TreeNode> path) {

        if (root == null) {
            return false;
        }

        path.add(root);

        if (root == target) {
            return true;
        }

        if (dfs(root.left, target, path) ||
            dfs(root.right, target, path)) {
            return true;
        }

        // Backtrack
        path.remove(path.size() - 1);

        return false;
    }
}