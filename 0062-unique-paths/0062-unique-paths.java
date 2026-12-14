class Solution {
    public int uniquePaths(int m, int n) {
        // Simple recursion
        // return f(0,0,m,n);

        //Memoisation
        // int[][] dp = new int[m+1][n+1];
        // for(int[]rows: dp){
        //     Arrays.fill(rows, -1);
        // }
        // return f2(0,0,m,n,dp);

        return f3(m, n);
    }
    int f(int i, int j, int m, int n){
        //if we cross boundary
        if(i>=m || j>=n) return 0;
        //if we reach destination 
        if(i==m-1&& j==n-1) return 1;

        //else move down
        int down = f(i+1, j, m, n);
        int right = f(i, j+1, m, n);

        return down + right;
    }

    int f2(int i, int j, int m, int n, int[][]dp){
        //here dp[i][j] means how many paths from i and j to dest
        //dp[i][j] 
        //if we cross boundary
        if(i>=m || j>=n) return 0;
        //if we reach destination 
        if(i==m-1&& j==n-1) return 1;
        //complementary dp logic
        if(dp[i][j]!=-1) return dp[i][j];

        //else move down
        int down = f2(i+1, j, m, n,dp);
        int right = f2(i, j+1, m, n, dp);

        return dp[i][j] =  down + right;
    }
    int f3(int m, int n){
        int dp[][] =  new int[m+1][n+1];
        for(int i=m-1; i>=0;i--){
            for(int j=n-1; j>=0; j--){
                if(i==m-1 && j==n-1) dp[i][j]=1;
                else{
                int down = 0;
                int right = 0;
                if(i<m-1) down = dp[i+1][j];
                if(j<n-1) right = dp[i][j+1];
                dp[i][j] = right + down;
                }
            }
        }
        return dp[0][0];
    }

}