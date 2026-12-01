public class Leetcode485 {
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1};
        int count = 0;
        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                count++;
            } else {
                if (count > temp) {
                    temp = count;
                }
                count = 0;
            }
        }
        if (count > temp) {
            temp = count;
        }
        System.out.println(temp);
    }
}
