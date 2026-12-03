class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length;
        int cols=matrix[0].length;
        int left=0;
        int right=row*cols-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            int mid_val=matrix[mid/cols][mid%cols];
            if(mid_val==target){
                return true;
            }
            if(mid_val<target)
            {
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return false;
    }
}