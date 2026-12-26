class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> myMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int result = target - nums[i];
            if(myMap.containsKey(result)){
                return new int[]{myMap.get(result), i};
            }
            myMap.put(nums[i], i);
        }

        return new int[]{};
    }
}
