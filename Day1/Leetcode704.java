import java.util.*;
public class Leetcode704 {
    public static void main(String[] args) {
        int[] nums = {2, 5, 1, 5,3 , 7};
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