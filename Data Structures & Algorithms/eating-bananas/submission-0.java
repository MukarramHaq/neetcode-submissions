class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // We will be searching in the range.
        // The range will be the from the minimum value in the array
        // to the maximum value in the array. The reason being is that the slowest possible
        // bananas that koko can eat is 1 banana per hour and the maximum banana that she
        // can eat is the maximum value in the pile array(worst-case scenario).

        // We chose one because that is within our range and can be a possible answer.
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        // Initally, we don't know what the answer is, so we assume the largest possilbe
        // as the worst case.
        int res = r;

        while(l <= r){
            int k = l + (r - l) / 2;
            long totalTime = 0;
            for(int p : piles){
                totalTime += Math.ceil((double) p / k);
            }

            if(totalTime <= h){
                res = k;
                r = k - 1;
            }else{
                l = k + 1;
            }
        }

        return res;

    }
}
