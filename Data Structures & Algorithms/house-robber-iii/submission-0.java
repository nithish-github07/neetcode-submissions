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
    public int rob(TreeNode root) {
        int[] res = dfs(root);
        return Math.max(res[0],res[1]);
    }
    public int[] dfs(TreeNode root){
        if(root == null){
            return new int[]{0,0};
        }

        int[] leftChild = dfs(root.left);
        int[] rightChild = dfs(root.right);

        int[] res = new int[]{root.val + leftChild[1] + rightChild[1], Math.max(leftChild[0],leftChild[1]) + Math.max(rightChild[0],rightChild[1])};

        return res;
    }
}