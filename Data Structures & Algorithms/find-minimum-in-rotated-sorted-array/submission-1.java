class Solution {
    public int findMin(int[] nums) {
        // Binary Search Approach
        int max = Integer.MAX_VALUE;
        int min;
        for(int i = 0; i < nums.length; i++){
            max = Math.min(max, nums[i]);
        }
        return max;
    }
}
