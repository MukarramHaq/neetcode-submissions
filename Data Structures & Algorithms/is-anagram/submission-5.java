class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> myMapS = new HashMap<>();
        HashMap<Character, Integer> myMapT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            myMapS.put(s.charAt(i), myMapS.getOrDefault(s.charAt(i), 0) + 1);
            myMapT.put(t.charAt(i), myMapT.getOrDefault(t.charAt(i), 0) + 1);
        }

        return myMapS.equals(myMapT);

    }
}
