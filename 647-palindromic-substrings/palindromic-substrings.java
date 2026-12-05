class Solution {
     public boolean check(String s,int i , int j){
        while(i<j){
           if(s.charAt(i)==s.charAt(j)){
            i++;j--;
           }
           else return false; 
        }
        return true;
    }
    public int countSubstrings(String s) {
        int c=0;
        int len=s.length();
     for(int i=0;i<len-1;i++){
            for(int j=len-1;j>i;j--){
if(s.charAt(i)==s.charAt(j)){
    String s1=s.substring(i,j+1);
    boolean f=check(s1,0,s1.length()-1);
    if(f){
        c++;
      
    }
}
            }
        }
        return len+c;
    }
}