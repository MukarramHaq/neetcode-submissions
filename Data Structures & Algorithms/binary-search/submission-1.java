class Solution {
    public int search(int[] nums, int target) {
        // Do Brute Force solution only if you are not able to find the
        // optimal solution first.
        
        // Find the middle value
        // check if the middle value is smaller or greater than the target value.
        // if its lower, search the left part and if its higher search the right part

        int l = 0, r = nums.length - 1;

        while (l <= r){
            int mid = l + (r - l) / 2;

            if(nums[mid] == target){
                return mid;
            }

            if(target < nums[mid]){
                r = mid - 1;
            }

            if(target > nums[mid]){
                l = mid + 1;
            }
        }

        return -1;
        
    }
}
