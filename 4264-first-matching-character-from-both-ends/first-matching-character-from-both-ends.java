class Solution {
    public int firstMatchingIndex(String s) {
        int right=s.length()-1;
        int left=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(left)==s.charAt(right)){
                return left;
            }
                right--;
                left++;
        }
        return -1;
    }
}