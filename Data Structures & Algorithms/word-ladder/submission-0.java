class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);
        Set<String> visited = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        visited.add(beginWord);
        int count = 0;
        while(!q.isEmpty()){
            count++;
            int size = q.size();
            for(int i = 0; i < size; i++){
                String w = q.poll();
                if(w.equals(endWord)){
                    return count;
                }
                for(int j = 0; j < w.length(); j++){
                    for(char k = 'a'; k <= 'z'; k++){
                        if(w.charAt(j) == k) continue;
                        char[] ca = w.toCharArray();
                        ca[j] = k;
                        String newWord = new String(ca);                        
                        if(set.contains(newWord) && !visited.contains(newWord)){
                            q.offer(newWord);
                            visited.add(newWord);
                        }
                    }
                }
            }
        }
        return 0;
    }

    
}
