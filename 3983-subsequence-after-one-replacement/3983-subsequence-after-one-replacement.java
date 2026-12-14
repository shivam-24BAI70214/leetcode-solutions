class Solution {
    public boolean canMakeSubsequence(String s, String t) {
      int n=s.length();
      int m=t.length();
      if(n>m){
        return false;
      }
      int[] prefix=new int[n];
      int j=0;
      for(int i=0;i<n;i++){
        while(j<m && t.charAt(j)!=s.charAt(i)){
            j++;
        }
        if(j<m){
            prefix[i]=j;
            j++;
        }
        else{
            prefix[i]=m;
        }
      }
      if(prefix[n-1]<m){
        return true;
      }
      int[] suffix=new int[n];
      int k=m-1;
      for(int i=n-1;i>=0;i--){
        while(k>=0 && t.charAt(k)!=s.charAt(i)){
            k--;
        }
        if(k>=0){
            suffix[i]=k;
            k--;
        }
        else{
            suffix[i]=-1;
        }
      }
      for(int i=0;i<n;i++){
        int left=(i>0)?prefix[i-1]:-1;
        int right=(i+1<n)?suffix[i+1]:m;
        if(left<m && right>=0 && right-left>=2){
            return true;
        }
      }
      return false;  
    }
}