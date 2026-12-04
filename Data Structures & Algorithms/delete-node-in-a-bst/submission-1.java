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
    public TreeNode deleteNode(TreeNode root, int key) {
        root = delete(root,key);
        return root;
    }
    public TreeNode delete(TreeNode root, int key){
        if(root == null){
            return null;
        }
        
        if(key < root.val){
            root.left = delete(root.left,key);
        }
        else if(key > root.val){
            root.right = delete(root.right, key);
        }
        else{
            if(root.left == null && root.right == null){
                return null;
            }
            else if(root.left != null && root.right != null){
                //replacing inorder successor - smallest element in the right subtree
                int inordSuc = findInorderSuccessor(root.right);
                root.val = inordSuc;
                root.right = delete(root.right,inordSuc);
            }
            else if(root.left != null){
                return root.left;
            }
            else if(root.right != null){
                return root.right;
            }
        }

        return root;
    }

    public int findInorderSuccessor(TreeNode root){
        if(root.left != null){
            return findInorderSuccessor(root.left);
        }
        return root.val;
    }
}