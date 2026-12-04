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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        root = insertNode(root,val);
        return root;
    }
    public TreeNode insertNode(TreeNode root, int val){
        if(root == null){
            return new TreeNode(val);
        }

        if(val < root.val){
            root.left = insertNode(root.left,val);
        }
        else if(val > root.val){
            root.right = insertNode(root.right,val);
        }

        return root;
    }
}