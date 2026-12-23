package io.github.badrinathan.techclinic.dsa.arrays.inplace;

import java.util.Arrays;

public final class LC283MoveZeroes {
    /**
     * Move all zeroes to the end of nums in place, keeping nonzero values in order.
     * The input contains 1 to 10,000 integers. Aim for O(n) time and O(1) extra space.
     */
    public void moveZeroes(int[] nums) {
        int read = 0, write = 0;
        while (read < nums.length) {
            if (nums[read] != 0 && nums[write] != 0) {
                write++;
            } else if (nums[read] != 0 && nums[write] == 0) {
                int temp = nums[read];
                nums[read] = nums[write];
                nums[write] = temp;
                write++;
            }
            read++;
        }
    }

    public static void main(String[] args) {
        LC283MoveZeroes exercise = new LC283MoveZeroes();
        exercise.runExample(new int[] { 0, 1, 0, 3, 12 }, new int[] { 1, 3, 12, 0, 0 });
        exercise.runExample(new int[] { 1, 0, 2, 0, 3 }, new int[] { 1, 2, 3, 0, 0 });
        exercise.runExample(new int[] { 0, 0, -2, -2, 0 }, new int[] { -2, -2, 0, 0, 0 });
        exercise.runExample(new int[] { 4, 5, 0, 0 }, new int[] { 4, 5, 0, 0 });
        exercise.runExample(new int[] { 3, -1, 2 }, new int[] { 3, -1, 2 });
        exercise.runExample(new int[] { 0 }, new int[] { 0 });
    }

    private void runExample(int[] nums, int[] expected) {
        System.out.printf("Input %s, expected %s, ", Arrays.toString(nums), Arrays.toString(expected));
        try {
            moveZeroes(nums);
            System.out.printf("got %s (%s)%n", Arrays.toString(nums),
                    Arrays.equals(nums, expected) ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
