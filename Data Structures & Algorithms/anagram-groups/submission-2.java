class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> myMap = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            char[] charArr = strs[i].toCharArray();
            Arrays.sort(charArr);
            String sortedStr = Arrays.toString(charArr);
            if(!myMap.containsKey(sortedStr)){
                myMap.put(sortedStr, new ArrayList<String>());
            }
            myMap.get(sortedStr).add(strs[i]);
        }

        return new ArrayList<List<String>>(myMap.values());
    }
}
