class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int max1=Integer.MIN_VALUE;
        for(int num:nums){
            num=Math.abs(num);
            if(num>max){
                max1=max;
                max=num;
            }
            else if(num>max1){
                max1=num;
            }
        }
        return (long)max1*max*100000;
    }
}