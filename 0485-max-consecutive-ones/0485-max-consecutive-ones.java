class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=Integer.MIN_VALUE;
        int runningCount=0;
        for(int num:nums){
            
            if(num==1){
                runningCount+=1;
            }else{
                runningCount=0;
            }
            max=Math.max(max,runningCount);
            
        }
        return max;
    }
}