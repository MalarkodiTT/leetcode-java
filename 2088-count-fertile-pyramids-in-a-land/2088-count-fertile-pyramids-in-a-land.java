class Solution {
    public int countPyramids(int[][] grid) {
        int dp[][] = new int[grid.length][grid[0].length];
        int count = 0;
        for(int i=1;i<grid.length;i++){
            for(int j=2;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    if(grid[i-1][j-1]==1 && grid[i][j-2]==1 && grid[i][j-1]==1){
                        dp[i][j] = Math.min(Math.min(dp[i-1][j-1],dp[i][j-2]),dp[i][j-1]) + 1;
                        count += dp[i][j];
                    }
                }
            }
        }
        dp = new int[grid.length][grid[0].length];
        for(int i = 0 ;i < grid.length/2;i++){
            int temp[] = grid[i];
            grid[i] = grid[grid.length-i-1];
            grid[grid.length-i-1] = temp;
        }

        for(int i=1;i<grid.length;i++){
            for(int j=2;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    if(grid[i-1][j-1]==1 && grid[i][j-2]==1 && grid[i][j-1]==1){
                        dp[i][j] = Math.min(Math.min(dp[i-1][j-1],dp[i][j-2]),dp[i][j-1]) + 1;
                        count += dp[i][j];
                    }
                }                
            }
        }
        return count;
    }
}