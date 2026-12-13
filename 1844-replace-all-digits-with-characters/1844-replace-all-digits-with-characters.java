class Solution {
    public String replaceDigits(String s) {
        if(s.length()==1) return s;
        int n = s.length();
        String ans = "";
        int i;
        for( i=1; i<n; i+=2){
            char c = s.charAt(i-1);
            ans += c;
            if(i<n){
            char x = shift(s.charAt(i-1), s.charAt(i));
            ans += x;
            }
        } 
        return ans + s.substring(i-1);
    }
    private char shift(char c, char x){
        return (char)(c + (x - '0'));
    }
}