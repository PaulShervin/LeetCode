class Solution {
    public int titleToNumber(String c) {
        int res=0;
        for(int i=0;i<c.length();i++)
        {
            char ch=c.charAt(i);
            res=res*26+(ch-'A'+1);
        }
        return res;
    }
}