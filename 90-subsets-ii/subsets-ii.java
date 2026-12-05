class Solution {
    List<List<Integer>> list=new ArrayList<>();
    public void bt(int[] nums,List<Integer> res,int ptr){
        if(ptr==nums.length){
            list.add(new ArrayList<>(res));
            return;
        }
        res.add(nums[ptr]);
        bt(nums,res,ptr+1);
        res.remove(res.size()-1);
        int nextptr=ptr+1;
        while(nextptr<nums.length && nums[ptr]==nums[nextptr]){
            nextptr++;
        }
        bt(nums,res,nextptr);
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        list=new ArrayList<>();
        bt(nums,new ArrayList<>(),0);
        return list;
    }
}