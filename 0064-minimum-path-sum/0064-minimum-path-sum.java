class Solution {
    public int minPathSum(int[][] grid) {
        /*
        lets define the dp state.
        
        given min sum from top left(0,0) to bottom right(m-1,n-1)
        
        so let dp[i][j] -> sum of path from i and j to dest

        so for tabulation we need 2 loops from m-1, n-1 to 0,0

        then we have to cal right and bottom, which ever is smallest pick that
        

        */
        return f(grid); 
    }
    int f(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m+1][n+1];

        //start traversal 
        for(int i=m-1; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                
                if(i==m-1 && j==n-1){
                    dp[i][j] = grid[m-1][n-1];
                    continue;
                }
                int right = Integer.MAX_VALUE, down = Integer.MAX_VALUE;
                if(j<n-1) right = dp[i][j+1];
                if(i<m-1) down = dp[i+1][j];

                dp[i][j] = grid[i][j] + Math.min(right, down);
            }
        }
        return dp[0][0];
    }
}