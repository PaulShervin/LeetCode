class Solution {
    public int uniquePathsWithObstacles(int[][] og) {
        int n=og.length;
        int m=og[0].length;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(og[i][j]==1)
                {
                    dp[i][j]=-1;
                }
                else{
                    dp[i][j]=1;
                }
            }
        }
        if (dp[0][0] == -1 || dp[n - 1][m - 1] == -1) {
            return 0;
        }
        for(int i=1;i<n;i++)
        {
            if(dp[i][0]!=-1)
            {
                dp[i][0]=(dp[i-1][0]==-1)?0:dp[i-1][0];
            }
        }
        for(int j=1;j<m;j++)
        {
            if(dp[0][j]!=-1)
            {
                dp[0][j]=(dp[0][j-1]==-1)?0:dp[0][j-1];
            }
        }
        for(int i=1;i<n;i++)
        {
            for(int j=1;j<m;j++)
            {
                if (dp[i][j] != -1) {
                    int fromTop = (dp[i - 1][j] == -1) ? 0 : dp[i - 1][j];
                    int fromLeft = (dp[i][j - 1] == -1) ? 0 : dp[i][j - 1];
                    dp[i][j] = fromTop + fromLeft;
                }
            }
        }
        return dp[n-1][m-1];
    }
}