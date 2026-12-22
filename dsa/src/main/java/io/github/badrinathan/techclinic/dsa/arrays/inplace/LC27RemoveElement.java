package io.github.badrinathan.techclinic.dsa.arrays.inplace;

import java.util.Arrays;

public final class LC27RemoveElement {
    /**
     * Modify nums in place and return the count k of elements unequal to val.
     * Keep those elements, including duplicates, in the first k positions in any order.
     * Ignore the remaining positions. Aim for O(n) time and O(1) extra space.
     */
    public int removeElement(int[] nums, int val) {
        int read = 0, write = 0;
        while(read < nums.length) {
            if(nums[read] != val){
                nums[write] = nums[read];
                write++;
            };
            read++;
        }

        return write;
    }

    public static void main(String[] args) {
        LC27RemoveElement exercise = new LC27RemoveElement();
        exercise.runExample(new int[] { 3, 2, 2, 3 }, 3, new int[] { 2, 2 });
        exercise.runExample(new int[] { 3, 2, 2, 3, 4 }, 3, new int[] { 2, 2, 4 });
        exercise.runExample(new int[] { 2, 2, 2 }, 2, new int[] {});
        exercise.runExample(new int[] { 1, 2, 3 }, 5, new int[] { 1, 2, 3 });
        exercise.runExample(new int[] {}, 1, new int[] {});
    }

    private void runExample(int[] nums, int val, int[] expected) {
        System.out.printf("nums=%s, val=%d, expected k=%d, ", Arrays.toString(nums), val, expected.length);
        try {
            int k = removeElement(nums, val);
            boolean passed = k == expected.length && k <= nums.length;
            if (passed) {
                // Compare only the valid prefix, allowing any order.
                int[] actual = Arrays.copyOf(nums, k);
                Arrays.sort(actual);
                Arrays.sort(expected);
                passed = Arrays.equals(actual, expected);
            }
            System.out.printf("got k=%d, nums=%s (%s)%n", k, Arrays.toString(nums), passed ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
