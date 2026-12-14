class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        return f(obstacleGrid);
    }
    int f(int[][] obstacleGrid){
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int dp[][] = new int[m+1][n+1];

        for(int i=m-1; i>=0; i--){
            for(int j=n-1; j>=0; j--){

                if(obstacleGrid[i][j]==1) dp[i][j] = 0;
                else if(i==m-1 && j==n-1) dp[i][j] =  1;
                else{
                    int right = 0; int down = 0;
                    if(i<m) down = dp[i+1][j];
                    if(j<n) right = dp[i][j+1];

                    dp[i][j] = down + right;
                }
            }
        }
        return dp[0][0];
    }
}