class Solution {
    public int maxProfit(int[] prices) {
        int len = prices.length;
        int max = 0;
        int min = prices[0];
        for(int i=0; i<len; i++){
            int sell = prices[i];
            min = Math.min(min, prices[i]);
            int profit = sell - min;
            max = Math.max(profit, max);
        }
        return max;
    }
}
