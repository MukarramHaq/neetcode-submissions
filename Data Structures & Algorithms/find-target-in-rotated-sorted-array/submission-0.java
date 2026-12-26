class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;

        while(l <= r){
            if(nums[l] != target){
                l++;
            }else if(nums[l] == target){
                return l;
            }

            if(nums[r] != target){
                r--;
            }else if(nums[l] == target){
                return r;
            }
        }

        return -1;
    }
}
