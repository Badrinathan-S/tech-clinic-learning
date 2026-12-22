package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;

public final class LC1480RunningSumOf1DArray {
    /**
     * Returns an array whose element at index i is the sum of nums[0] through nums[i].
     */
    public int[] runningSum(int[] nums) {
        int [] result = new int[nums.length];
        if(nums.length == 0) return result;
        result[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            result[i] = result[i-1] + nums[i];
        }
        return result;
    }

    public static void main(String[] args) {
        LC1480RunningSumOf1DArray exercise = new LC1480RunningSumOf1DArray();
        runExample(exercise, new int[]{1, 2, 3, 4}, new int[]{1, 3, 6, 10});
        runExample(exercise, new int[]{4, -2, 0, 3}, new int[]{4, 2, 2, 5});
        runExample(exercise, new int[]{-5}, new int[]{-5});
    }

    private static void runExample(LC1480RunningSumOf1DArray exercise, int[] nums, int[] expected) {
        System.out.printf("%s, expected %s%n", Arrays.toString(nums), Arrays.toString(expected));
        try {
            System.out.println("Actual " + Arrays.toString(exercise.runningSum(nums)));
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
