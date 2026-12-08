class Solution {
    public int minimumAverageDifference(int[] nums) {
       // 2 5 3 9 5 3
       // pref: 2 7 10 19 24 27 suff: 3 8 17 20 25 27
       // for int i =0 i<n i++
       //2 - 25
       //7 - 20 //index = 1 index2=3
       //10 - 17 index 2 index2 2
       // 19 - 8 index 3 index 1
       //24 - 3
       int n = nums.length;
       long[] pref = new long[n];
       long[] suff = new long[n];
       pref[0] = nums[0];
       suff[0] = nums[n-1];
       //cal pref sum
       for(int i=1; i<n; i++) pref[i] = pref[i-1] + nums[i];
       //pref[0]=2 pref[1]=2+5=7 pref[2]=7+3=10
       //cal suff sum
       for(int i=1; i<n; i++) suff[i] = suff[i-1] + nums[n-1-i];
        //suff[0]=3
        //suff[1]=3+5=8
        //27/6=4
       long minDiff = pref[n-1]/n;
        int index = n-1;
       for(int i=0; i<n-1; i++){
        long diff = Math.abs((pref[i]/(i+1))-(suff[n-2-i]/(n-i-1)));
        if(diff < minDiff || diff==minDiff && i<index){
                minDiff = diff;
                index = i;
        }
       }
       return index;
    }
}