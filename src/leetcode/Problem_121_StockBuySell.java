package leetcode;

public class Problem_121_StockBuySell {
    public int maxProfit(int[] prices) {
        int maxProfit = 0, sellPrice = prices[0], buyPrice = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < buyPrice) {
                buyPrice = prices[i];
                sellPrice = buyPrice;
            } else if (prices[i] > sellPrice) {
                sellPrice = prices[i];
                maxProfit = Math.max(maxProfit, sellPrice - buyPrice);
            }
        }

        return maxProfit;
    }
}
