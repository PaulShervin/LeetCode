class Solution {
    public boolean checkStraightLine(int[][] coordinates) {
        int dx=coordinates[1][0]-coordinates[0][0];
        int dy=coordinates[1][1]-coordinates[0][1];
        for(int i=2;i<coordinates.length;i++){
            int current_dx=coordinates[i][0]-coordinates[0][0];
            int current_dy=coordinates[i][1]-coordinates[0][1];
            if((dx*current_dy)!=(dy*current_dx)){
                return false;
            } 
        }
        return true;
    }
}