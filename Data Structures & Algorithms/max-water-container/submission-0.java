class Solution {
    public int maxArea(int[] heights) {
        // Do Brute Force solution only if you are not able to find the
        // optimal solution first.

        int res = 0;
        // Let's try and make every possible container
        for(int i = 0; i < heights.length; i++){
            for(int j = i + 1; j < heights.length; j++){
                // We need to find the area. So we will use the formula for area = width * height
                int area = (j - i) * Math.min(heights[i], heights[j]);
                res = Math.max(area, res);
            }
        }

        return res;

    }
}
