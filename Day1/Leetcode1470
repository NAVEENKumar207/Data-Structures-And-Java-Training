import java.util.Arrays;

/**
 * Solves LeetCode 1470, "Shuffle the Array." The input contains two halves,
 * x1 through xn followed by y1 through yn; this program interleaves them as
 * x1, y1, x2, y2, and so on, then prints the shuffled array.
 *
 * For nums = [2, 5, 1, 3, 4, 7] and n = 3, the result is
 * [2, 3, 5, 4, 1, 7]. The loop places values from the first half at even
 * indexes and values from the second half at odd indexes. It takes O(n) time
 * for an input of length 2n and uses O(n) additional space.
 */
public class Leetcode1470 {
    public static void main(String[] args) {
        int[] nums = {2, 5, 1, 3, 4, 7};
        int n = 3;
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                ans[i] = nums[i / 2];
            } 
            else {
                ans[i] = nums[n + (i / 2)];
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}
