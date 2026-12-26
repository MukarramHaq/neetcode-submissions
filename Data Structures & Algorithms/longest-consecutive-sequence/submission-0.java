class Solution {
    public int longestConsecutive(int[] nums) {
        // Every element in the array as the start of the sequence.
        HashSet<Integer> set = new HashSet<>();

        for(int n: nums){
            set.add(n);
        }

        int longest = 0;
        for(int n: set){
            if(!set.contains(n - 1)){
                int currentNum = n;
                int count = 1;

                while(set.contains(currentNum + 1)){
                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
