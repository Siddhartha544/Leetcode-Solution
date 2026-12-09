class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, res);
        return res;
    }

    private void dfs(TreeNode root, int remainingSum, List<Integer> path, List<List<Integer>> res) {
        if (root == null) {
            return;
        }

        path.add(root.val);

        if (root.left == null && root.right == null) {
            if (remainingSum == root.val) {
                res.add(new ArrayList<>(path));
            }
        } else {
            int newRemainingSum = remainingSum - root.val;

            dfs(root.left, newRemainingSum, path, res);
            dfs(root.right, newRemainingSum, path, res);
        }

        path.remove(path.size() - 1);
    }
}