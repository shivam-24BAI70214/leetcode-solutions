class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        int r=operations.length;
        int c=operations[0].length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        int rowNum=0;
        while(rowNum<r){
            int toBeReplaced=operations[rowNum][0];
            int index=map.get(toBeReplaced);
            nums[index]=operations[rowNum][1];
            map.remove(toBeReplaced);
            map.put(operations[rowNum][1],index);
            rowNum++;
        }
        return nums;
    }
}