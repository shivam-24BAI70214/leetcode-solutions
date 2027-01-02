class Solution {
    public int secondHighest(String s) {
        int max1=-1;
        int max2=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1' || s.charAt(i)=='2' || s.charAt(i)=='3' || s.charAt(i)=='4' || s.charAt(i)=='5' || s.charAt(i)=='6' || s.charAt(i)=='7' || s.charAt(i)=='8' || s.charAt(i)=='9' || s.charAt(i)=='0'){
                if(s.charAt(i)-'0' > max1){
                    max2=max1;
                    max1=s.charAt(i)-'0';
                }
                else if((s.charAt(i)-'0' > max2) && (s.charAt(i)-'0' < max1)){
                    max2=s.charAt(i)-'0';
                }
            }
        }
        return max2;
    }
}