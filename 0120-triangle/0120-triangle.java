class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int i = triangle.size();
        int j = triangle.get(i-1).size();
        int[][] dp = new int[i][j];
        for(int s=0; s<i; s++){
        Arrays.fill(dp[s], Integer.MAX_VALUE);
        }
        // return f(triangle, 0, 0, i,  dp);
        //tabulation
        // return f2(triangle);
        //space optimised
        // return f3(triangle);

        //Practice 1
        // return recur(triangle, 0, 0, i);

        // return recur2(triangle, 0, 0, i,  dp);

        return recur3(triangle);
        


    }
    int f(List<List<Integer>>  triangle,int i, int j, int n, int[][]dp){
        //base case : if i am in n-1 row return 
        if(i==n-1) return triangle.get(i).get(j);
        if(dp[i][j]!= Integer.MAX_VALUE) return dp[i][j];

        int d = triangle.get(i).get(j) + f(triangle, i+1, j, n, dp);
        int dg = triangle.get(i).get(j) + f(triangle, i+1, j+1, n, dp);

        return dp[i][j] = Math.min(d, dg);
    }

    int f2(List<List<Integer>>  triangle){
        int n = triangle.size();
        int[][] dp = new int[n][triangle.get(n-1).size()];
        for(int i=0; i<triangle.get(n-1).size(); i++){
            dp[n-1][i] = triangle.get(n-1).get(i);
        }
        for(int i=triangle.size()-2; i>=0; i--){
            for(int j=i; j>=0; j--){
               int d = triangle.get(i).get(j) + dp[i+1][j];
                int dg = triangle.get(i).get(j) + dp[i+1][j+1];
                dp[i][j] = Math.min(d, dg);
            }
        }
        return dp[0][0];
    }

 int f3(List<List<Integer>>  triangle){
        int n = triangle.size();
        int[] future = new int[n];
        for(int i=0; i<triangle.get(n-1).size(); i++){
            future[i] = triangle.get(n-1).get(i);
        }
        for(int i=triangle.size()-2; i>=0; i--){
            int[] curr = new int[n];
            for(int j=i; j>=0; j--){
               int d = triangle.get(i).get(j) + future[j];
                int dg = triangle.get(i).get(j) + future[j+1];
                curr[j] = Math.min(d, dg);
            }
            future = curr;
        }
        return future[0];
    }












    int recur(List<List<Integer>>  triangle,int i, int j, int n){
        // if we are already at the last row
        //1. Base case
        if(i == n - 1 ){
            return triangle.get(i).get(j); //return the element in whatever col we are
        }

        //Recursive condition :  for a tree
        //              2 
        //            3   4
        // we have 2 choices -> down (i+1, j) or diagonal(i+1, j+1)
        return triangle.get(i).get(j) + Math.min(recur(triangle, i+1, j, n), recur(triangle, i+1,j+1,n));
    }

    int recur2(List<List<Integer>>  triangle,int i, int j, int n, int[][] dp){
        //1. Base case
        if(i == n - 1 ){
            return triangle.get(i).get(j); //return the element in whatever col we are
        }
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];

        //Recursive condition :  for a tree
        //              2 
        //            3   4
        // we have 2 choices -> down (i+1, j) or diagonal(i+1, j+1)
        return dp[i][j] = triangle.get(i).get(j) + Math.min(recur2(triangle, i+1, j, n, dp), recur2(triangle, i+1,j+1,n, dp));
    }

    int recur3(List<List<Integer>>  triangle){
        int m = triangle.size();
        int[][] dp = new int[m+1][m+1];
        for(int i=0; i<m; i++){
            dp[m-1][i] = triangle.get(m-1).get(i);
        }


        //Iteration from last row to up
        //we start from i = n - 2 because the last row is already filled up
        for(int i=m-2; i>=0; i--){
            for(int j=0; j<=i; j++){ //this is because (n-2)th row has n elements // like 
            //here 2th row has 3 elements 0th 1th 2th
            dp[i][j] = triangle.get(i).get(j) + Math.min(dp[i+1][j], dp[i+1][j+1]);

            }
        }
        return dp[0][0];
    }
}