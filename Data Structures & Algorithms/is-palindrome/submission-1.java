class Solution {
    public boolean isPalindrome(String s) {
        // Solve using Two Pointer Algorithm
        // How to get rid of special characters and white space in java
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        // String finalStr = str.toLowerCase();

        int left_pointer = 0;
        int right_pointer = str.length() - 1;

        while (left_pointer < right_pointer){
            if(str.charAt(left_pointer) == str.charAt(right_pointer)){
                left_pointer++;
                right_pointer--;
            }else if(str.charAt(left_pointer) != str.charAt(right_pointer)){
                return false;
            }
        }

        return true;
        
    }
}
