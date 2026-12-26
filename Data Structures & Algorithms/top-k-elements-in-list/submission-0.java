class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Using Bucket Sort and HashMap
        Map<Integer, Integer> map = new HashMap<>();
        // Creates an array of List
        List<Integer>[] freq = new List[nums.length + 1];

        // Creates an ArrayList on every freq index.
        for(int i = 0; i < freq.length; i++){
            freq[i] = new ArrayList<>();
        }

        // Entering value in the HashMap
        for(int n: nums){
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        // Filling our bucket
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int index = 0;
        for(int i = freq.length - 1; i > 0 && index < k; i--){
            for(int n: freq[i]){
                res[index++] = n;
                if(index == k){
                    return res;
                }
            }
        }

        return res;

    }
}
