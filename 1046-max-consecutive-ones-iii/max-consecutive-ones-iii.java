class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0,j=0;
        int s=0,maxs=0;
        while((j<=nums.length-1)&&(i<=j)){
        
            if(nums[j]==0){
                if(k>0){
                    k--;
                    s++;
                    j++;

                }else{
                    if(nums[i]==0){ 
                    k++;
                    s--;
                    if(s<0){
                        k=0;
                        s=0;
                        j++;
                    }
                    i++;
                }
                else
                {
                    s--;
                    i++;
                }
            }
            }
            else{
                s++;
                j++;
            }
            if(maxs<s)maxs=s;
        
        }
        return maxs;
    }
}