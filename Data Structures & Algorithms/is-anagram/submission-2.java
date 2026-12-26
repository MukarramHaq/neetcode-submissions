class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> myMap = new HashMap<>();
        HashMap<Character, Integer> myMap2 = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            myMap.put(s.charAt(i), myMap.getOrDefault(s.charAt(i), 0) + 1);
            myMap2.put(t.charAt(i), myMap2.getOrDefault(t.charAt(i), 0) + 1);
        }

        return myMap.equals(myMap2);

    }
}
