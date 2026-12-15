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
        int[][]dp = new int[m+1][m+1];
        for(int rows[] : dp) Arrays.fill(rows, Integer.MAX_VALUE);

        int min2 = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            min2 = Math.min(min2, f2(matrix, 0, i, m, n, dp));
        }
        return min2;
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
}