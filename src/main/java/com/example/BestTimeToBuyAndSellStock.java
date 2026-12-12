package com.example;

public class BestTimeToBuyAndSellStock {
        public int maxProfit(int[] prices) {

            int minPrice = Integer.MAX_VALUE;
            int maxProfit = 0;

            for (int price : prices) {

                // Find the lowest buying price
                minPrice = Math.min(minPrice, price);

                // Calculate profit if we sell today
                int profit = price - minPrice;

                // Keep the maximum profit
                maxProfit = Math.max(maxProfit, profit);
            }
//          TC :- O(n)
//          SC :- O(1)
            return maxProfit;
        }

//        public int maxProfit(int[] prices) {
//
//            int minPrice = prices[0];
//            int maxProfit = 0;
//
//            for (int i = 1; i < prices.length; i++) {
//
//                if (prices[i] < minPrice) {
//                    minPrice = prices[i];
//                }
//
//                int profit = prices[i] - minPrice;
//
//                if (profit > maxProfit) {
//                    maxProfit = profit;
//                }
//            }
//
//            return maxProfit;
//        }

    public static void main(String[] args) {
        int[] nums = {7,1,5,3,6,4};
        BestTimeToBuyAndSellStock solution = new BestTimeToBuyAndSellStock();
        System.out.println(solution.maxProfit(nums));
    }
}
