class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int n=operations[i][0];
            int m=operations[i][1];
            int ind=map.get(n);
            map.remove(n);
            map.put(m,ind);
            nums[ind]=m;
        }
        return nums;
    }
}