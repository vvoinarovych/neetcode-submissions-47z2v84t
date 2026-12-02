class Solution {
    public int numDecodings(String s) {
        if(s.length() < 1 || s.charAt(0) == '0'){
            return 0;
        }
        int[] memo = new int[s.length() + 1];
        memo[0] = 1;
        memo[1] = 1; 

        for(int i = 2; i <= s.length(); i++){
            int ways = 0;
            if(s.charAt(i - 1) != '0'){
                ways += memo[i - 1];
            }
            int two = Integer.parseInt(s.substring(i - 2, i));
            if(two >= 10 && two <= 26){
                ways += memo[i - 2];
            }
            memo[i] = ways;
        }   
        return memo[s.length()];
    }
    
    
}
