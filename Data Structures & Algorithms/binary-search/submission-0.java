class Solution {
    public int search(int[] nums, int target) {
        // Do Brute Force solution only if you are not able to find the
        // optimal solution first.
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return i;
            }
        }

        return -1;
        
    }
}
