class Solution {
    int f=0;
       public boolean validPalindrome1(String s,int i ,int j) {
        while(i<j){
        if(s.charAt(i)==s.charAt(j)){
            if(i==j) return true;
            i++;
            j--;
            
        } else return false;
        }
        return true;
        
       }
    public boolean validPalindrome(String s) {
    
       int i=0, j=s.length()-1;
       while(i<=j){
        if(s.charAt(i)==s.charAt(j)){
            if(i==j||i+1==j) return true;
            i++;
            j--;
            
        }
        else if(f==0){
         boolean yes1= validPalindrome1(s,i+1,j);
          boolean yes2= validPalindrome1(s,i,j-1);
 f=1;
 if(yes1||yes2) return true;
 else return false;
            }
            else{
                return false;
            }
            }
           
            
      
           
        return true; 
       }
        
       
    }
