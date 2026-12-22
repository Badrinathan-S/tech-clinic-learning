package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;

public final class LC1295FindNumbersWithEvenNumberOfDigits {
    /** Count the numbers with an even number of decimal digits. Inputs range from 1 to 100000. */
    public int findNumbers(int[] nums) {
       int evenNumbers = 0;
       for(int  i=0;i<nums.length;i++){
        int countDigits = 0;
        int value = nums[i];
        while(value > 0) {
            countDigits++;
            value /= 10;
        }
        if(countDigits % 2 ==0) {
            evenNumbers++;
        }
       }
       return evenNumbers;
    }

    public static void main(String[] args) {
        LC1295FindNumbersWithEvenNumberOfDigits exercise = new LC1295FindNumbersWithEvenNumberOfDigits();
        exercise.runExample(new int[] { 12, 345, 2, 6, 7896 }, 2);
        exercise.runExample(new int[] { 555, 901, 482, 1771 }, 1);
        exercise.runExample(new int[] { 1, 9, 100, 999, 10000, 99999 }, 0);
        exercise.runExample(new int[] { 10, 99, 1000, 9999, 100000 }, 5);
        exercise.runExample(new int[] { 1000 }, 1);
    }

    private void runExample(int[] nums, int expected) {
        System.out.printf("%s, expected %d, ", Arrays.toString(nums), expected);
        try {
            int actual = findNumbers(nums);
            System.out.printf("got %d (%s)%n", actual, actual == expected ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
