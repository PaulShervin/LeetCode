class Solution {
    public List<Integer> postorder(Node root) {
        List<Integer> res=new ArrayList<>();
        if(root==null)
        {
            return res;
        }
        for(Node child:root.children)
        {
            res.addAll(postorder(child));
        }
        res.add(root.val);
        return res;
    }
}