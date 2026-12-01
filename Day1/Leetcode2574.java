import java.util.*;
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
