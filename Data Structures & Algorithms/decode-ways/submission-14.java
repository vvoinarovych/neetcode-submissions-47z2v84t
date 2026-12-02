class Solution {
    public int numDecodings(String s) {
        if(s.length() < 1 || s.charAt(0) == '0'){
            return 0;
        }
        
        int prev2 = 1;
        int prev1 = 1; 

        for(int i = 2; i <= s.length(); i++){
            int ways = 0;
            if(s.charAt(i - 1) != '0'){
                ways += prev1;
            }
            int two = Integer.parseInt(s.substring(i - 2, i));
            if(two >= 10 && two <= 26){
                ways += prev2;
            }            
            prev2 = prev1;
            prev1 = ways;
        }   
        return prev1;
    }
    
    
}
