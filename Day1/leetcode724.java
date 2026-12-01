/**
 * Solves LeetCode 724, "Find Pivot Index." A pivot index is a position whose
 * left-side sum equals its right-side sum; the value at the pivot itself is
 * excluded from both sums. The program scans indexes in order, prints the
 * first pivot it finds, and prints -1 if no pivot exists.
 *
 * For arr = [1, 7, 3, 6, 5, 6], the result is 3. It recomputes the left and
 * right sums at each position, taking O(n^2) time and O(1) auxiliary space.
 */
public class Leetcode724 {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 7, 3, 6, 5, 6};
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            int leftSum = 0;
            int rightSum = 0;
            for (int j = 0; j < i; j++) {
                leftSum += arr[j];
            }
            for (int j = i + 1; j < arr.length; j++) {
                rightSum += arr[j];
            }
            if (leftSum == rightSum) {
                System.out.println(i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(-1);
        }
    }
}

