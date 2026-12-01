import java.util.*;

/**
 * Solves LeetCode 2574, "Left and Right Sum Differences." For each array
 * position, the program sums the values strictly to its left and strictly to
 * its right, stores the absolute difference between those sums, and prints
 * the resulting array. A side with no values has a sum of zero.
 *
 * For nums = [10, 4, 8, 3], the result is [15, 1, 11, 22]. The nested loops
 * recompute both sums for every position, so the running time is O(n^2);
 * the result array uses O(n) additional space.
 */
public class Leetcode2574 {
    public static void main(String[] args) {
        int[] nums = {10, 4, 8, 3};
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int leftSum = 0;
            int rightSum = 0;
            for (int j = 0; j < i; j++) {
                leftSum += nums[j];
            }
            for (int j = i + 1; j < nums.length; j++) {
                rightSum += nums[j];
            }
            answer[i] = Math.abs(leftSum - rightSum);
        }
        System.out.println(Arrays.toString(answer));
    }
}
