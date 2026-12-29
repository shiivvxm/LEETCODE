class Solution {

    public TreeNode solve(int[] preorder, int[] inorder,
                          int start, int end, int[] idx) {

        if (start > end) {
            return null;
        }

        int rootVal = preorder[idx[0]];
        TreeNode root = new TreeNode(rootVal);

       int i = start;

        for (; i <= end; i++) {
            if (inorder[i] == rootVal) {
                break;
            }
        }

        idx[0]++;

        root.left = solve(preorder, inorder, start, i - 1, idx);

        root.right = solve(preorder, inorder, i + 1, end, idx);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        int[] idx = {0};
        int n = preorder.length;

        return solve(preorder, inorder, 0, n - 1, idx);
    }
}