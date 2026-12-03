class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        return dfs(s, wordDict, new HashMap<>());
    }

    private boolean dfs(String s, List<String> dict, Map<String, Boolean> cache){
        if(s.isEmpty()){
            return true;
        }
        if(cache.containsKey(s)){
            return cache.get(s);
        }

        boolean result = false;
        for(String w : dict){
            if(s.startsWith(w)){
                int len = w.length();
                String newString = s.substring(len, s.length());
                if(dfs(newString, dict, cache)){
                    result = true;
                    break;
                }
            }
        }
        cache.put(s, result);
        return result;
    }
}
