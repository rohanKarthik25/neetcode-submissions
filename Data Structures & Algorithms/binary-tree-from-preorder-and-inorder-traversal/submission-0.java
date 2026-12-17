class Solution {
    private int preIdx = 0, inIdx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder, inorder, null);
    }

    private TreeNode build(int[] preorder, int[] inorder, Integer stop) {
        if (inIdx == inorder.length || (stop != null && inorder[inIdx] == stop)) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[preIdx++]);
        root.left = build(preorder, inorder, root.val);
        inIdx++;
        root.right = build(preorder, inorder, stop);
        return root;
    }
}