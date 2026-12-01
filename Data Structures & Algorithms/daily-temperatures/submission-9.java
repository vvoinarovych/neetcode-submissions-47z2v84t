class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[temperatures.length];
        for(int i = 0; i < temperatures.length; i++){
            int t = temperatures[i];
            while(!stack.isEmpty() && t > temperatures[stack.peek()]){
                int tmp = stack.pop();
                result[tmp] = i - tmp;
            }
            stack.push(i);
        }
        return result;
    }
}
