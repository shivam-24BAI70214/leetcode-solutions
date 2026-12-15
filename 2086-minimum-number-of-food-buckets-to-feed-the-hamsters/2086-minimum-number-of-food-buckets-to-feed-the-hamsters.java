class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int foodBucket=0;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)!='H'){
                continue;
            }
            if(i+1<n && hamsters.charAt(i+1)=='.'){
                foodBucket++;
                i+=2;
            }
            else if(i-1>=0 && hamsters.charAt(i-1)=='.'){
                foodBucket++;
            }
            else{
                return -1;
            }
        }
        return foodBucket;
    }
}