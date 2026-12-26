class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> myMap = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            char[] strToCharArr = strs[i].toCharArray();
            Arrays.sort(strToCharArr);
            String modifiedString = Arrays.toString(strToCharArr);
            if(!myMap.containsKey(modifiedString)){
                myMap.put(modifiedString, new ArrayList<String>());
            }
            myMap.get(modifiedString).add(strs[i]);
        }

        return new ArrayList<List<String>>(myMap.values());

    }
}
