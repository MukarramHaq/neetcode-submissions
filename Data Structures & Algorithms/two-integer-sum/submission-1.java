class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> myMap = new HashMap<>();
        for(int i = 0 ; i < nums.length; i++){
            int res = target - nums[i];
            if(myMap.containsKey(res)){
                return new int[]{myMap.get(res), i};
            }
            myMap.put(nums[i], i);
        }
        return new int[]{};
    }
}
