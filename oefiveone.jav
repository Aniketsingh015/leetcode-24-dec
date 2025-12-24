public class oefiveone {

    static class Solution {
        public String reverseWords(String s) {
            String[] word = s.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();

            for (int i = word.length - 1; i >= 0; i--) {
                sb.append(word[i]).append(" ");
            }
            return sb.toString().trim();
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String input = "  the   sky   is blue  ";
        String result = sol.reverseWords(input);

        System.out.println("Original String: \"" + input + "\"");
        System.out.println("Reversed Words: \"" + result + "\"");
    }
}