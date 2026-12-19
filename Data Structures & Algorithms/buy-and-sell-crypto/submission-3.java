class Solution {
    public int maxProfit(int[] prices) {
        int buyVal = prices[0];
        int maxProfit = 0;

        for (int price : prices) {
            if (price < buyVal) {
                buyVal = price;
                continue;
            } else {
                maxProfit = Math.max(maxProfit, price - buyVal);
            }
        }

        return maxProfit;
    }
}
