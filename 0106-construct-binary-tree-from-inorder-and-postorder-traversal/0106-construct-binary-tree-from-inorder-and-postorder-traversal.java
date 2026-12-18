class Solution {
    public TreeNode helper(int[] inorder, int[] postorder,
                           int inS, int inE,
                           int postS, int postE) {
        if (inS > inE) return null;

        TreeNode root = new TreeNode(postorder[postE]);

        int i = inS;
        for (; i <= inE; i++) {
            if (inorder[i] == root.val) break;
        }

        int leftSize = i - inS;
        int rightSize = inE - i;

        root.left = helper(inorder, postorder,
                           inS, i - 1,
                           postS, postS + leftSize - 1);

        root.right = helper(inorder, postorder,
                            i + 1, inE,
                            postE - rightSize, postE - 1);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        return helper(inorder, postorder, 0, n - 1, 0, n - 1);
    }
}