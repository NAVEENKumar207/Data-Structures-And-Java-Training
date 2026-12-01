public class Leetcode1732 {
    public static void main(String[] args) {
        int[] gain = new int[]{-4,-3,-2,-1,4,3,2};
        int currentAltitude = 0;
        int maxAltitude = 0;
        for (int i = 0; i < gain.length; i++) {
            currentAltitude = currentAltitude + gain[i];
            if (currentAltitude > maxAltitude) {
                maxAltitude = currentAltitude;
            }
        }
        System.out.println(maxAltitude);
    }
}
