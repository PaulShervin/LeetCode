class Solution {
    List<List<Integer>> list=new ArrayList<>();
    public void bt(int[] nums,List<Integer> res,int ptr){
        if(ptr==nums.length){
            list.add(new ArrayList<>(res));
            return;
        }
        bt(nums,res,ptr+1);
        res.add(nums[ptr]);
        bt(nums,res,ptr+1);
        res.remove(res.size()-1);
        
    }
    public List<List<Integer>> subsets(int[] nums) {
        list=new ArrayList<>();
        bt(nums,new ArrayList<>(),0);
        return list;
    }
}