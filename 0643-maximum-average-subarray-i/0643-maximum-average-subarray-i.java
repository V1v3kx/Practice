class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0;
        for(int i=0;i<k;i++){
            sum=sum+nums[i];
        }
        double answer=sum;
        int first=0;
        int second=k-1;
        while(second<nums.length-1){
            sum=sum-nums[first]+nums[second+1];
            answer=Math.max(answer,sum);
            first++;
            second++;
        }
        return answer/k;
    }
}