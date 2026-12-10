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
    public int ans=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        find(root);
        return ans;

    }
    public int find(TreeNode root){
        if(root==null){
            return 0;
        }
        int left1=Math.max(0,find(root.left));
        int right1=Math.max(0,find(root.right));
        int add=Math.max(left1,right1)+root.val;
        ans=Math.max(ans,Math.max(left1+right1+root.val,add));
        return add;
        
        
    }
}