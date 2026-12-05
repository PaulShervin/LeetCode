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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> answer=new ArrayList<>();
        if(root==null){
            return answer;
        }
        // if(root.left==null && root.right==null){
        //     return answer;
        // }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty())
        {
            int size=queue.size();
            List<Integer> level_ele=new ArrayList<>();
            for(int i=0;i<size;i++)
            {
                TreeNode curr_ele=queue.poll();
                level_ele.add(curr_ele.val);
                if(curr_ele.left!=null)
                {
                    queue.offer(curr_ele.left);
                }
                if(curr_ele.right!=null)
                {
                    queue.offer(curr_ele.right);
                }
            }
            answer.add(level_ele);
        }
        return answer;

    }
}