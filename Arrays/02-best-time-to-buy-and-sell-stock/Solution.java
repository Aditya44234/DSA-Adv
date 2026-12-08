class BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        int max_profit = 0;
        int min_price = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length; i++) {
            int curr_price = prices[i];
            if (curr_price < min_price)
                min_price = curr_price;
            int curr_cal = curr_price - min_price;
            if (curr_cal > max_profit) {
                max_profit = curr_cal;
            }
        }
        return max_profit;
    }

    public static void main(String[] args) {
        System.out.println("Best Time to Buy and Sell Stock");
        int[] arr={7,1,5,3,6,4};
        int ans=maxProfit(arr);
        System.out.println("Answer : "+ans);

    }

}
