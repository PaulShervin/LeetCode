class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        char [] bucket=hamsters.toCharArray();
        int ind=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(bucket[i]!='H'){
                continue;
            }
            if(i>0 && bucket[i-1]=='B'){
                continue;
            }
            else if(i+1<n && bucket[i+1]=='.'){
                bucket[i+1]='B';
                count++;
            }
            else if(i>0 && bucket[i-1]=='.'){
                bucket[i-1]='B';
                count++;
            }
            else{
                return -1;
            }
        }
        return count;
    }
}