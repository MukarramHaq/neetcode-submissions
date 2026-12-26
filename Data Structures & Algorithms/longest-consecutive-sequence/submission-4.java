class Solution {
    public int longestConsecutive(int[] nums) {
        // We also have to keep track of the longest one. There can be more
        // than one sequences.
        // int sequence = 0;
        int longestSequence = 0;
        int currentNum = 0;
        Set<Integer> mySet = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            mySet.add(nums[i]);
        }

        for(int n: mySet){
            if(!mySet.contains(n - 1)){
                int sequence = 1;
                while(mySet.contains(n + sequence)){
                    sequence++;
                }
                longestSequence = Math.max(sequence, longestSequence);
            }
        }

        return longestSequence;
    }
}
