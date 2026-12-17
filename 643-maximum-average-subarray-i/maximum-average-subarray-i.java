class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i=0,j=k-1;
        double avg,max=-99999;
        double sum=0;
while(j<nums.length){
    if(i==0){
        int x=i;
        while(x<=j){
            sum+=nums[x];
            x++;
        }
        
    }
    else{
        sum=sum-nums[i-1]+nums[j];

    }
    avg=(sum/k);
        if(max<avg)max=avg;
        i++;
        j++;
}
return max;
    }
}