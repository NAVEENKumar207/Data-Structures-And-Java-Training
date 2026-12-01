import java.util.Arrays;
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
