import java.util.*;

/**
 * Solves LeetCode 704, "Binary Search." It repeatedly checks the middle
 * element of an ascending, sorted integer array and discards the half that
 * cannot contain the target. If found, it prints the target's zero-based
 * index; if not found, this implementation prints nothing.
 *
 * Example: nums = [1, 2, 3, 5, 5, 7] and target = 3 prints 2. The sorted-input
 * requirement is essential for binary search to be correct. The algorithm
 * takes O(log n) time and O(1) additional space.
 */
public class Leetcode704 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 5, 5, 7};
        int target = 3;
        int left=0,right = nums.length-1;
        while(left <= right ){
            int mid = (left + right) /2;
            if(nums[mid] == target){
                System.out.println(mid);
                break;
            }else if(nums[mid] < target ){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
    }
}