
public class StockProfitOptimized {

    public static void main(String[] args) {

        int[] prices = { 7, 2, 5, 1, 8, 3, 9 };

        int minPrice = prices[0];

        int maxProfit = 0;

        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < prices.length; i++) {

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {

                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}
