class Solution {
    public int findMin(int[] nums) {
        // Brute force approach
        Arrays.sort(nums);
        return nums[0];
    }
}
