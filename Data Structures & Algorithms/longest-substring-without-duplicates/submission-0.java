class Solution {
    public int lengthOfLongestSubstring(String s) {
        int L = 0;
        int length = Integer.MIN_VALUE;
        Set<Character> set = new HashSet<>();

        for(int R = 0; R < s.length(); R++){
            if(!set.contains(s.charAt(R))){
                set.add(s.charAt(R));
            }else{
                while(set.contains(s.charAt(R))){
                    if(s.charAt(L) == s.charAt(R)){
                        set.remove(s.charAt(L));
                        L++;
                    }else{
                        set.remove(s.charAt(L));
                        L++;
                    }
                }
                set.add(s.charAt(R));
            }
            length = Math.max(length, R - L + 1);
        }

        if(length == Integer.MIN_VALUE){
            return 0;
        }
        return length;

    }
}
