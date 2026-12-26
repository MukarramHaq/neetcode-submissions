class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> mapS = new HashMap<>();
        Map<Character, Integer> mapT = new HashMap<>();

        char [] sArr = s.toCharArray();
        char [] tArr = t.toCharArray();

        for(int i = 0; i < sArr.length; i++){
            if(!mapS.containsKey(sArr[i])){
                mapS.put(sArr[i], 1);
            }
            mapS.put(sArr[i], mapS.get(sArr[i]) + 1);
        }

        for(int i = 0; i < tArr.length; i++){
            if(!mapT.containsKey(tArr[i])){
                mapT.put(tArr[i], 1);
            }
            mapT.put(tArr[i], mapT.get(tArr[i]) + 1);
        }

        return mapS.equals(mapT);

    }
}
