public class threefiftyfour {
    static class Solution {
        public String reverseVowels(String s) {
            char[] arr = s.toCharArray();
            int left = 0;
            int right = arr.length - 1;
            String vowels = "aeiouAEIOU";

            while (left < right) {
                while (left < right && vowels.indexOf(arr[left]) == -1) {
                    left++;
                }
                while (left < right && vowels.indexOf(arr[right]) == -1) {
                    right--;
                }

                char temp = arr[right];
                arr[right] = arr[left];
                arr[left] = temp;

                left++;
                right--;
            }
            return new String(arr);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String input = "hello world";
        String result = sol.reverseVowels(input);

        System.out.println("Original String: " + input);
        System.out.println("After Reversing Vowels: " + result);
    }
    }

