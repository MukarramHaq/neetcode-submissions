class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> myMap = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            char[] charArr = strs[i].toCharArray();
            Arrays.sort(charArr);
            String newStr = Arrays.toString(charArr);
            if(!myMap.containsKey(newStr)){
                myMap.put(newStr, new ArrayList<String>());
            }
            myMap.get(newStr).add(strs[i]);
        }
        return new ArrayList<>(myMap.values());
    }
}
