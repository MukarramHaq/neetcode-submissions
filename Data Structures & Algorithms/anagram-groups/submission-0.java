class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // 1. Create a HashMap
        HashMap<String, List<String>> myMap = new HashMap<>();
        ArrayList<String> strList = new ArrayList<>();

        // 2. Populate the map using for loop
        for(int i = 0; i < strs.length; i++){
            // 3. convert the string to char array
            char [] charArr = strs[i].toCharArray();
            // 4. sort the array and convert it into a string
            Arrays.sort(charArr);
            String sortedStr = Arrays.toString(charArr);

            // 3. Check if sortedStr is in the map
            if(!myMap.containsKey(sortedStr)){
                // 4. Add it to the map as key and create alist of string as a value
                myMap.put(sortedStr, new ArrayList<String>());
            }

            myMap.get(sortedStr).add(strs[i]);

        }

        return new ArrayList<List<String>>(myMap.values());
    }
}
