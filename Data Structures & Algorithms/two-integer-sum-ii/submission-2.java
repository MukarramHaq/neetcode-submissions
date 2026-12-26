class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;
        System.out.println(r);

        while(l < r){
            if(numbers[l] + numbers[r] > target){
                r--;
                continue;
            }
            if(numbers[l] + numbers[r] < target){
                l++;
                continue;
            }
            if(numbers[l] + numbers[r] == target){
                return new int[]{++l, ++r};
            }
        }
        return new int[]{};
    }
}
