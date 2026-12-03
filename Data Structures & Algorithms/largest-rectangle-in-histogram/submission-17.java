class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<int[]> stack = new ArrayDeque<>();
        int max = 0;

        for(int i = 0; i < heights.length; i++){
            int idx = i;
            while(!stack.isEmpty() && heights[i] < stack.peek()[0]){
                int[] pop = stack.pop();
                int id = pop[1];
                int h = pop[0];
                idx = id;
                max = Math.max(max, h * (i - id));
            }
            stack.push(new int[]{heights[i], idx});
        }
        while(!stack.isEmpty()){
            int[] pop = stack.pop();
                int id = pop[1];
                int h = pop[0];               
                max = Math.max(max, h * (heights.length - id));
        }
        return max;
    }
}
