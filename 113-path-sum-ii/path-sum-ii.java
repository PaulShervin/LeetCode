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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list=new ArrayList<>();
        if(root==null){
            return list;
        }
        if(root.left== null && root.right==null && targetSum==root.val){
            list.add(new ArrayList<>(Arrays.asList(root.val)));
            return list;
        }
        list.addAll(pathSum(root.left,targetSum-root.val));
        list.addAll(pathSum(root.right,targetSum-root.val));
        for(List<Integer> path:list){
            path.add(0,root.val);
        }
        return list;
    }
}