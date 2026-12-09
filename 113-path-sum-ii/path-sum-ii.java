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
        find(root,targetSum,new ArrayList<>(),list);
        return list;
    }
    public void find(TreeNode root,int sum,List<Integer> list,List<List<Integer>> arr){
        if(root==null){
            return;
        }
        list.add(root.val);
        if(root.left ==null && root.right==null && sum==root.val){
            arr.add(new ArrayList<>(list));
        }
        else{
            find(root.left,sum-root.val,list,arr);
            find(root.right,sum-root.val,list,arr);
        }
        list.remove(list.size()-1);

    }
}