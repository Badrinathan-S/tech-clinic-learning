package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;

public final class LC121BestTimeToBuyAndSellStock {
    /**
     * prices[i] is the stock price on day i. Buy on one day and sell on a later day.
     * Return the maximum profit, or 0 if no profit is possible.
     * Constraints: 1 <= prices.length <= 100000, 0 <= prices[i] <= 10000.
     */
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int profit = 0;
        for (int i=0; i<prices.length;i++) {
            if(prices[i] < minPrice) {
                minPrice = prices[i];
            }else {
                profit = profit > (prices[i] - minPrice) ? profit : (prices[i] - minPrice);
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        LC121BestTimeToBuyAndSellStock exercise = new LC121BestTimeToBuyAndSellStock();
        exercise.runExample(new int[] { 7, 1, 5, 3, 6, 4 }, 5);
        exercise.runExample(new int[] { 7, 6, 4, 3, 1 }, 0);
        exercise.runExample(new int[] { 5 }, 0);
        exercise.runExample(new int[] { 2, 4, 1 }, 2);
        exercise.runExample(new int[] { 3, 3, 3 }, 0);
        exercise.runExample(new int[] { 2, 1, 2, 1, 0, 1, 2 }, 2);
    }

    private void runExample(int[] prices, int expected) {
        System.out.printf("%s, expected %d, ", Arrays.toString(prices), expected);
        try {
            int actual = maxProfit(prices);
            System.out.printf("got %d (%s)%n", actual, actual == expected ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
