class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int left = 0;
        int right = left + 1;
        while (right < prices.length){
            if(prices[right] > prices[left]){
                int profit = prices[right] - prices[left];

                if (profit > maxProfit){
                    maxProfit = profit;
                }
            }
            else{
                left = right;
            }
            right++;
        }
        return maxProfit;
    }
}
