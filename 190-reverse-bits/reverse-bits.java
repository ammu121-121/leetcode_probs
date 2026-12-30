class Solution {
    public static  int getbit(int n , int i){
if(((n)&(1<<i))==0) return 0 ;
else return 1;
    }
    public int reverseBits(int n) {
        int a=0,b=31;
        while(a<b){
            int i=getbit(n,a);
            int j=getbit(n,b);
            if(i!=j){
                n=n^(1<<a);
                n=n^(1<<b);
               
            }
             a++;
            b--;
        }
        return n;
    }
}