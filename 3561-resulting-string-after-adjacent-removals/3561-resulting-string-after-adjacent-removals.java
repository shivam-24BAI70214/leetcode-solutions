class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            int length=sb.length();
            if(length>0 && isConsecutive(sb.charAt(length-1),c)){
                sb.deleteCharAt(length-1);
            }
            else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
    private boolean isConsecutive(char a,char b){
        int diff=Math.abs(b-a);
        return diff==1 || diff==25;
    }
}