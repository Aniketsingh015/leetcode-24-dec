public class sixzerofive {
    static class Solution {
        public boolean canPlaceFlowers(int[] flowerbed, int n) {
            for (int i = 0; i < flowerbed.length && n > 0; i++) {
                if (flowerbed[i] == 0 &&
                   (i == 0 || flowerbed[i - 1] == 0) &&
                   (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {

                    flowerbed[i] = 1;
                    n--;
                }
            }
            return n == 0;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] flowerbed = {1, 0, 0, 0, 1};
        int n = 1;

        boolean result = sol.canPlaceFlowers(flowerbed, n);

        System.out.println("Can place " + n + " flowers: " + result);
    }
}
