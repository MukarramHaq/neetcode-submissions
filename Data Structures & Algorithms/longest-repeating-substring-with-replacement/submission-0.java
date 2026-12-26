class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> myMap = new HashMap<>();
        int L = 0;
        int res = 0;

        for(int R = 0; R < s.length(); R++){
            myMap.put(s.charAt(R), myMap.getOrDefault(s.charAt(R), 0) + 1);

            while((R - L + 1) - Collections.max(myMap.values()) > k){
                char cl = s.charAt(L);
                myMap.put(cl, myMap.get(cl) - 1);
                L++;
            }
            res = Math.max(res, R - L + 1);
        }
        return res;
    }
}
