class Solution {
    public int trap(int[] height) {
        int lMax = 0;
        int rMax = 0;

        int l = 0;
        int r = height.length - 1;

        int result = 0;
        while(l < r){
            int left = height[l];
            int right = height[r];

            if(left < right){
                lMax = Math.max(lMax, left);
                result += lMax - left;
                l++;
            }else{
                rMax = Math.max(rMax, right);
                result += rMax - right;
                r--;
            }           
            
        }
        return result;
    }
}
