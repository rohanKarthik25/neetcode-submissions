/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    private int dfs(TreeNode node, int val){
        if(node == null){
            return 0;
        }
        int res;
        if (node.val >= val) {
            res = 1;
        } else {res = 0;}
        val = Math.max(val,node.val);
        res+=dfs(node.left,val);
        res+=dfs(node.right,val);
        return res;
    }
    public int goodNodes(TreeNode root) {
        return dfs(root,root.val);
    }
}
