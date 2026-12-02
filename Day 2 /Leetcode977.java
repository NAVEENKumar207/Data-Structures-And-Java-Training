import java.util.Arrays;
public class Leetcode977 {
    public static void main (String[] args){
        int[] arr = new int[]{-4,-1,0,3,10};
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i]*arr[i];
        }
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
