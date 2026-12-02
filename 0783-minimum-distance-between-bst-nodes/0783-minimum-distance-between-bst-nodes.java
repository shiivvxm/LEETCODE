class Solution {

    int prev = -1;
    int min = Integer.MAX_VALUE;

    public int minDiffInBST(TreeNode root) {

        inorder(root);

        return min;
    }

    public void inorder(TreeNode root) {

        // Base condition
        if(root == null) return;

        // Left subtree
        inorder(root.left);

        // Current node
        if(prev != -1) {
            min = Math.min(min, root.val - prev);
        }

        // Update previous value
        prev = root.val;

        // Right subtree
        inorder(root.right);
    }
}