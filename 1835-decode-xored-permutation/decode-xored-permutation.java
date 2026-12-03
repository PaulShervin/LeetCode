class Solution {
    public int[] decode(int[] encoded) {
        int en_length=encoded.length;
        int[] prem=new int[en_length+1];
        prem[en_length]=last_element(en_length+1,encoded);
        for(int i=prem.length-2;i>=0;i--){
            prem[i]=prem[i+1]^encoded[i];
        }
        return prem;
    }
    public int last_element(int arr_length,int[] encoded){
        int n_xor=1;
        for(int i=2;i<=arr_length;i++)
        {
            n_xor^=i;
        }
        int a_xor=0;
        for(int i=0;i<encoded.length;i+=2)
        {
            a_xor^=encoded[i];
        }
        return n_xor^a_xor;
    }
}