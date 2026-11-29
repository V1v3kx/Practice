class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            int number=nums[i];
            int runningCount=0;
            while(number>0){
                number=number/10;
                runningCount=runningCount+1;
            }
            if(runningCount%2==0){
                count+=1;
            }
        }
        return count;
    }
}