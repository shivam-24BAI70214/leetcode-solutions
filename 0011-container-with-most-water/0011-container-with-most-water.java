class Solution {
    public int maxArea(int[] height) {
        int distance=(height.length)-1;
        int n=height.length;
        int i=0;
        int j=n-1;
        int left=height[i];
        int right=height[j];
        int maxWater=0;
        while(distance!=0){
            int currWater=0;
            currWater=(Math.min(left,right))*distance;
            maxWater=Math.max(currWater,maxWater);
            if(left<right){
                left=height[++i];
                distance--;
            }
            else{
                right=height[--j];
                distance--;
            }
        }
        return maxWater;
    }
}