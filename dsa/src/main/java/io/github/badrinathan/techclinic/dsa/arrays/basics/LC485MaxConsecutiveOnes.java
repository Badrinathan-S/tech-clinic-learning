package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;

public final class LC485MaxConsecutiveOnes {
    /** Return the length of the longest run of ones in a binary array. */
    public int findMaxConsecutiveOnes(int[] nums) {

        int sum = 0;
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                sum++;
                max = sum > max ? sum : max;
                continue;
            }
            sum = 0;
        }
        return max;
    }

    public static void main(String[] args) {
        LC485MaxConsecutiveOnes exercise = new LC485MaxConsecutiveOnes();
        exercise.runExample(new int[] { 0, 0, 0 }, 0);
        exercise.runExample(new int[] { 1, 1, 1 }, 3);
        exercise.runExample(new int[] { 1 }, 1);
        exercise.runExample(new int[] { 1, 0, 1, 0, 1 }, 1);
        exercise.runExample(new int[] { 1, 1, 0, 1, 1, 1 }, 3);
    }

    private void runExample(int[] nums, int expected) {
        System.out.printf("%s, expected %d, ", Arrays.toString(nums), expected);
        try {
            int actual = findMaxConsecutiveOnes(nums);
            System.out.printf("got %d (%s)%n", actual, actual == expected ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
