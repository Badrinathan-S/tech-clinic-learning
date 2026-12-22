package io.github.badrinathan.techclinic.dsa.arrays.basics;

import java.util.Arrays;

public final class LC66PlusOne {
    /**
     * Return the digits of the given non-negative integer plus one.
     * The input contains 1 to 100 decimal digits, most significant first.
     * There are no leading zeros except for zero itself.
     */
    public int[] plusOne(int[] digits) {
        int carry = 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            int sum = digits[i] + carry;
            digits[i] = sum % 10;
            carry = sum / 10;
            if (carry == 0) {
                return digits;
            }
        }

        // Only an input of all nines needs an extra digit.
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }

    public static void main(String[] args) {
        LC66PlusOne exercise = new LC66PlusOne();
        exercise.runExample(new int[] { 1, 2, 3 }, new int[] { 1, 2, 4 });
        exercise.runExample(new int[] { 1, 2, 9 }, new int[] { 1, 3, 0 });
        exercise.runExample(new int[] { 9, 2, 9 }, new int[] { 9, 3, 0 });
        exercise.runExample(new int[] { 9, 9, 9 }, new int[] { 1, 0, 0, 0 });
        exercise.runExample(new int[] { 0 }, new int[] { 1 });
    }

    private void runExample(int[] digits, int[] expected) {
        System.out.printf("%s, expected %s, ", Arrays.toString(digits), Arrays.toString(expected));
        try {
            int[] actual = plusOne(digits);
            System.out.printf("got %s (%s)%n", Arrays.toString(actual),
                    Arrays.equals(actual, expected) ? "PASS" : "FAIL");
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
