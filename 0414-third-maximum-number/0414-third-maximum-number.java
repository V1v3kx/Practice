class Solution {
    public int thirdMax(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }else if(nums.length==2){
            if(nums[0]>nums[1]){
                return nums[0];
            }else{
                return nums[1];
            }
        }else{
            long first=Long.MIN_VALUE;
            long second=Long.MIN_VALUE;
            long third=Long.MIN_VALUE;
            for(int num:nums){
                if(num>first){
                    third=second;
                    second=first;
                    first=(long)num;
                }else if(num>second && num<first){
                    third=second;
                    second=(long)num;
                }else if(num>third && num<second){
                    third=(long)num;
                }
            }
            return third==Long.MIN_VALUE ? (int)first : (int)third;
        }
    }
}