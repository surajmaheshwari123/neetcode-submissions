class Solution {
    public void sortColors(int[] nums) {
       int l = 0;
       int mid = 0;
       int r = nums.length-1;
       while (mid<=r){
        if(nums[mid] == 0){
            int a = nums[mid];
            nums[mid] = nums[l];
            nums[l] = a;
            mid++;
            l++;
        }else if(nums[mid] == 1){
            mid++;
        }else{
            int b = nums[mid];
            nums[mid] = nums[r];
            nums[r] = b;
            r--;
        }
       }
    }
}