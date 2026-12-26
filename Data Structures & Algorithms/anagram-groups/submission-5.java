class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i = 0 ; i < strs.length; i++){
            char[] charArr = strs[i].toCharArray();
            Arrays.sort(charArr);
            String sortedString = Arrays.toString(charArr);
            if(!map.containsKey(sortedString)){
                map.put(sortedString, new ArrayList<String>());
            }
            map.get(sortedString).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}
