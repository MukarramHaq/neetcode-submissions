class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> windows = new HashSet<>();
        int L = 0;

        for(int R = 0; R < nums.length; R++){
            if(R - L > k){
                windows.remove(nums[L]);
                L++;
            }
            if(windows.contains(nums[R])){
                return true;
            }
            windows.add(nums[R]);
        }
        return false;
    }
}