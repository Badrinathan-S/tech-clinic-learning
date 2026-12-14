package io.github.badrinathan.techclinic.dsa.arrays;

import java.util.Arrays;

public final class LC1920BuildArrayFromPermutation {
    /**
     * Given a permutation of 0 through nums.length - 1, return a new array
     * satisfying ans[i] = nums[nums[i]] for every index i.
     */
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums[i]];
        }
        return ans;
    }

    /**
     * Produce the same values as buildArray using O(1) extra space.
     * Modify nums and return the same array.
     */
    public int[] buildArrayInPlace(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int inner = nums[i] > nums.length ? nums[i] %  nums.length : nums[i];
            int newValue = nums[inner] > nums.length ? nums[inner] % nums.length : nums[inner];
            nums[i] = ((newValue * nums.length) + nums[i]);
        }
        for (int i=0; i<nums.length;i++){
            nums[i] = nums[i] / nums.length;
        }
        return nums;
    }

    public static void main(String[] args) {
        LC1920BuildArrayFromPermutation exercise = new LC1920BuildArrayFromPermutation();
        runExample(exercise, new int[] { 3, 0, 4, 2, 1 }, new int[] { 2, 3, 1, 4, 0 });
        runExample(exercise, new int[] { 0, 2, 1, 5, 3, 4 }, new int[] { 0, 1, 2, 4, 5, 3 });
        runExample(exercise, new int[] { 0 }, new int[] { 0 });
    }

    private static void runExample(LC1920BuildArrayFromPermutation exercise, int[] nums, int[] expected) {
        System.out.printf("%s, expected %s%n", Arrays.toString(nums), Arrays.toString(expected));
        System.out.println("New array " + Arrays.toString(exercise.buildArray(nums.clone())));
        int[] input = nums.clone();
        try {
            int[] result = exercise.buildArrayInPlace(input);
            System.out.printf("In place %s, same array %b%n", Arrays.toString(result), result == input);
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
