class Solution {
    public int candy(int[] rate) {
        int[] candy =new int[rate.length];
        Arrays.fill(candy,1);
        for(int i=1;i<candy.length;i++)
        {
            if(rate[i]>rate[i-1])
            {
                candy[i]=candy[i-1]+1;
            }
        }
        for(int i=candy.length-2;i>=0;i--)
        {
            if(rate[i]>rate[i+1])
            {
                candy[i]=Math.max(candy[i],candy[i+1]+1);
            }
        }
        int sum=0;
        for(int i:candy)
        {
            sum+=i;
        }
        return sum;

    }
}