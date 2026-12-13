class Solution {
    public String replaceDigits(String s) {
        String res="";
        res+=s.charAt(0);
        for(int i=1;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                res+=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
            }
            else if(Character.isLetter(s.charAt(i))){
                res+=(s.charAt(i));
            }
        }
        return res;
    }
}