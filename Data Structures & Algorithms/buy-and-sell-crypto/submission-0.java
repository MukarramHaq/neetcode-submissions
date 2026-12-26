class Solution {
    public int maxProfit(int[] prices) {
        int L = 0;
        int maxP = 0;
        int R = 1;

        while(R < prices.length){
            if(prices[L] < prices[R]){
                int profit = prices[R] - prices[L];
                maxP = Math.max(profit, maxP);
            }else{
                L = R;
            }
            R++;
        }

        return maxP;
    }
}
