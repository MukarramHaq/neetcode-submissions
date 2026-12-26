class Solution {
    public int maxArea(int[] heights) {
        // Do Brute Force solution only if you are not able to find the
        // optimal solution first.

        // int res = 0;
        // // Let's try and make every possible container
        // for(int i = 0; i < heights.length; i++){
        //     for(int j = i + 1; j < heights.length; j++){
        //         // We need to find the area. So we will use the formula for area = width * height
        //         int area = (j - i) * Math.min(heights[i], heights[j]);
        //         res = Math.max(area, res);
        //     }
        // }
        // return res;

        // A more optimal solution using two pointer technique
        int maxArea = 0;

        int l = 0, r = heights.length - 1;
        
        while(l < r){
            int area = (r - l) * Math.min(heights[l], heights[r]);
            maxArea = Math.max(area, maxArea);

            if(heights[l] < heights[r]){
                l++;
            }else if(heights[l] > heights[r]){
                r--;
            }else{
                // when heights are equal , you still make progress by moving one of the pointers
                // otherwise you'll be stuck in a loop where the pointers stay in the same position.
                l++; 
            }

        }

        return maxArea;

    }
}
