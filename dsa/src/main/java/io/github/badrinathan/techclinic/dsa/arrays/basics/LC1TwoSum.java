package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class LC1TwoSum {
    /**
     * Returns two distinct zero-based indices whose values sum to target.
     * Exactly one pair exists, and the indices may be returned in either order. made changes
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        LC1TwoSum exercise = new LC1TwoSum();
        runExample(exercise, new int[]{2, 7, 11, 15}, 9, new int[]{0, 1});
        runExample(exercise, new int[]{3, 3}, 6, new int[]{0, 1});
        runExample(exercise, new int[]{-4, 8, 2, 5}, -2, new int[]{0, 2});
    }

    private static void runExample(LC1TwoSum exercise, int[] nums, int target, int[] expected) {
        System.out.printf("%s, target %d, expected %s%n",
                Arrays.toString(nums), target, Arrays.toString(expected));
        try {
            System.out.println("Actual " + Arrays.toString(exercise.twoSum(nums, target)));
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
