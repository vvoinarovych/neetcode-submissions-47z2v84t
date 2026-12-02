class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int max = 0;
        int l = 0;
        for(int i = 0; i < s.length(); i++){
            char rchar = s.charAt(i);
            
            while(set.contains(rchar)){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(rchar);
            max = Math.max(max, set.size());
        }
        return max;
    }
}
