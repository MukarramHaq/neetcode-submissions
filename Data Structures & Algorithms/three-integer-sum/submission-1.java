class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // Sorts the array for two pointer algorithm
        Arrays.sort(nums);
        ArrayList<List<Integer>> res = new ArrayList<>();

        // the i represents the first number in the triplet.
        // It helps iterate through the array.
        // ensures each triplet starts with a unique number
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > 0) break; // If the first number is greater than that means no valid triplet can sum to zero beyond this point
            if(i > 0 && nums[i] == nums[i - 1]) continue; // Helps to avoid duplicate

            int l = i + 1, r = nums.length - 1;
            while(l < r){
                int threeSum = nums[i] + nums[l] + nums[r];
                if(threeSum > 0){
                    r--;
                }else if(threeSum < 0){
                    l++;
                }else{
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    // Avoids duplicate for l pointer
                    while(l < r && nums[l] == nums[l - 1]){
                        l++;
                    }
                }
            }

        }
        return res;
    }
}
