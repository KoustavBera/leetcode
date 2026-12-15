class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m  = matrix.length;
        int n = matrix[0].length;
        // return f(matrix, 0,0,m,n); wrong since we are assuming every falling path must start at (0,0)
        //but we can start from any row
        // int min = Integer.MAX_VALUE;
        // for(int i=0; i<n; i++){
        //     min = Math.min(min, f(matrix, 0, i, m, n));
        // }
        // return min;

        //now time to recurcise it
        // int[][]dp = new int[m+1][m+1];
        // for(int rows[] : dp) Arrays.fill(rows, Integer.MAX_VALUE);

        // int min2 = Integer.MAX_VALUE;
        // for(int i=0; i<n; i++){
        //     min2 = Math.min(min2, f2(matrix, 0, i, m, n, dp));
        // }
        // return min2;

        // now time for tab
        return f3(matrix);
    }
    int f(int[][]matrix,int i, int j,int m,int n){
        // there are 3 paths we can go left down or right
        // so we need to check boundary not to overflow the boundary
        // IMPORTANT: we write the boundary condition first 
        // suppose matrix[last row][-2] : not valid but it will pass the 2nd base case
         if(i<0 || i>=m || j<0 || j>=n) return Integer.MAX_VALUE;
         if(i==m-1) return matrix[i][j];
         

         return matrix[i][j] + Math.min(f(matrix, i+1, j-1, m, n), Math.min(f(matrix, i+1, j, m, n), f(matrix, i+1, j+1, m, n)));
    }

    //-----------------------------------
    // RECURSION
    //-----------------------------------
        int f2(int[][]matrix,int i, int j,int m,int n, int[][] dp){
        // there are 3 paths we can go left down or right
        // so we need to check boundary not to overflow the boundary
        // IMPORTANT: we write the boundary condition first 
        // suppose matrix[last row][-2] : not valid but it will pass the 2nd base case
         if(i<0 || i>=m || j<0 || j>=n) return Integer.MAX_VALUE;
         if(i==m-1) return matrix[i][j];
         if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];

         return dp[i][j] = matrix[i][j] + Math.min(f2(matrix, i+1, j-1, m, n,dp), Math.min(f2(matrix, i+1, j, m, n,dp), f2(matrix, i+1, j+1, m, n,dp)));
    }
    //-----------------------------------
    // TABULATION
    //-----------------------------------
        int f3(int[][]matrix){
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        //base case
        //  if(i==m-1) return matrix[i][j]; --> for recursion 
        //now for TABULATION
        for(int j=0; j<n; j++){
            dp[m-1][j] = matrix[m-1][j];
        }


        // now lets start iteration we will see what happens next
        for(int i=m-2; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                int left = Integer.MAX_VALUE;
                int down = Integer.MAX_VALUE;
                int right = Integer.MAX_VALUE;

                if(j>0) left = dp[i+1][j-1];
                down = dp[i+1][j];
                if(j<n-1) right = dp[i+1][j+1];

                dp[i][j] = matrix[i][j] + Math.min(left, Math.min(down, right));
            }
        }
        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            min = Math.min(min, dp[0][i]);
        }
        return min;

      }
}