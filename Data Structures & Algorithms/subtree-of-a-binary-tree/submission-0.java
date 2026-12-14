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
    private boolean isSame(TreeNode p, TreeNode q){
        if(p == null && q == null){
            return true;
        }
        if(p == null || q == null || p.val != q.val){
            return false;
        }
        return isSame(p.right,q.right) && isSame(p.left,q.left);
    }
    public boolean isSubtree(TreeNode root, TreeNode sub) {
        if(sub == null) {return true;}
        if(root == null) {return false;}

        return isSame(root,sub) || isSubtree(root.left,sub) || isSubtree(root.right,sub);
    }
}
