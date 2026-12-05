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
    public String longestPalindrome(String s) {
        int len= s.length();
        int max=0;
        String maxs=String.valueOf(s.charAt(0));
        for(int i=0;i<=len-2;i++){
            for(int j=len-1;j>=i;j--){
if(s.charAt(i)==s.charAt(j)){
    String s1=s.substring(i,j+1);
    boolean f=check(s1,0,s1.length()-1);
    if(f&&(max<s1.length())){
        max=s1.length();
        maxs=s1;
        break;
    }
}
            }
        }
        return maxs;
    }
}