class Solution {
    public void rotate(int[] nums, int k) {
        int index=0;
        int[] nums2=nums.clone();
        k=k%nums.length;
        for(int i=nums.length-k;i<nums.length;i++){
            nums[index]=nums2[i];
            index++;
        }
        for(int i=0;i<nums.length-k;i++){
            nums[index]=nums2[i];
            index++;
        }
    }
}