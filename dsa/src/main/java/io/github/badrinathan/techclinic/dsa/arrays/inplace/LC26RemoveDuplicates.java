package io.github.badrinathan.techclinic.dsa.arrays.inplace;

import java.util.Arrays;

public final class LC26RemoveDuplicates {
    /**
     * Given a nonempty array sorted in non-decreasing order, return the unique count k.
     * Store the unique values in order in the first k positions of nums.
     * Ignore the remaining positions. Aim for O(n) time and O(1) extra space.
     */
    public int removeDuplicates(int[] nums) {
        int read = 1, write = 0;
        while(read < nums.length){
            if(nums[write] != nums[read]) {
                write++;
                nums[write] = nums[read];
            }
            read++;
        }
        return ++write;
    }

    public static void main(String[] args) {
        LC26RemoveDuplicates exercise = new LC26RemoveDuplicates();
        exercise.runExample(new int[] { 1, 1, 2, 2, 3 }, new int[] { 1, 2, 3 });
        exercise.runExample(new int[] { 7 }, new int[] { 7 });
        exercise.runExample(new int[] { 4, 4, 4 }, new int[] { 4 });
        exercise.runExample(new int[] { -3, 0, 2 }, new int[] { -3, 0, 2 });
        exercise.runExample(new int[] { -2, -2, 0, 1, 1, 1 }, new int[] { -2, 0, 1 });
    }

    private void runExample(int[] nums, int[] expected) {
        System.out.printf("Input %s, expected k=%d and prefix %s, ",
                Arrays.toString(nums), expected.length, Arrays.toString(expected));
        try {
            int k = removeDuplicates(nums);
            boolean passed = k == expected.length && Arrays.equals(nums, 0, k, expected, 0, k);
            System.out.printf("got k=%d, nums=%s (%s)%n", k, Arrays.toString(nums), passed ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
