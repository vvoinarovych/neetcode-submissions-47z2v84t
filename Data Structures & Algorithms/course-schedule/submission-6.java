class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] pre = new int[numCourses];
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int[] p : prerequisites){
            int course = p[0];
            int pr = p[1];
            adj.computeIfAbsent(pr, v -> new ArrayList<>()).add(course);
            pre[course]++;
        }
        Deque<Integer> q = new ArrayDeque<>();
        for(int i = 0;i < numCourses; i++){
            if(pre[i] == 0){
                q.offer(i);
            }
        }
        int finished = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            finished++;
            for(int c : adj.getOrDefault(course, List.of())){
                pre[c]--;
                if(pre[c] == 0){
                    q.offer(c);
                }
            }
        }
        return finished == numCourses;

    }
}
