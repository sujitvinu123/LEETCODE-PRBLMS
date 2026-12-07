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
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if(root==null)return null;
        return hi(root,low,high);
    }
    public TreeNode hi(TreeNode r1,int l1,int r12){
        if(r1==null)return null;
        if(r1.val<l1)return hi(r1.right,l1,r12);
        if(r1.val>r12)return hi(r1.left,l1,r12);
        r1.left=hi(r1.left,l1,r12);
        r1.right=hi(r1.right,l1,r12);
        return r1;
    }
}