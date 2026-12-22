package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;

public final class LC1672RichestCustomerWealth {
    /**
     * Each row contains one customer's bank balances.
     * Return the greatest total wealth held by any one customer.
     */
    public int maximumWealth(int[][] accounts) {
        int maxSum = 0;
        for(int i=0; i<accounts.length;i++){
            int sum = 0;
            for(int j=0;j<accounts[i].length;j++){
                sum += accounts[i][j];
            }
            maxSum = sum > maxSum ? sum : maxSum;
        }
        return maxSum;
    }

    public static void main(String[] args) {
        LC1672RichestCustomerWealth exercise = new LC1672RichestCustomerWealth();
        exercise.runExample(new int[][] { { 1, 5 }, { 7, 3 }, { 3, 5 } }, 10);
        exercise.runExample(new int[][] { { 1, 2, 3 }, { 3, 2, 1 }, { 4, 5, 6 } }, 15);
        exercise.runExample(new int[][] { { 8 }, { 2 }, { 5 } }, 8);
        exercise.runExample(new int[][] { { 4, 2, 7 } }, 13);
        exercise.runExample(new int[][] { { 1, 2, 3 }, { 3, 2, 1 } }, 6);
    }

    private void runExample(int[][] accounts, int expected) {
        System.out.printf("%s, expected %d, ", Arrays.deepToString(accounts), expected);
        try {
            int actual = maximumWealth(accounts);
            System.out.printf("got %d (%s)%n", actual, actual == expected ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
