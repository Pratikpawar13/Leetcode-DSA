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
    boolean f = true;
    public boolean valid(TreeNode node, int[] prev) {
        if (node == null)
            return true;
        boolean v1 = valid(node.left, prev);
        if (f || prev[0] < node.val) {
            f = false;
            prev[0] = node.val;
        }else return false;
        boolean v2 = valid(node.right, prev);
        return v1 & v2;
    }
    public boolean isValidBST(TreeNode root) {
        int[] prev=new int[1];
        return valid(root,prev);
    }
}