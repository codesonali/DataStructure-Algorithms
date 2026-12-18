class Solution {
    public String countAndSay(int n) {

        // Base case
        String result = "1";

        // Generate sequence from 2 to n
        for (int i = 2; i <= n; i++) {

            StringBuilder sb = new StringBuilder();

            int j = 0;

            while (j < result.length()) {

                char ch = result.charAt(j);
                int count = 0;

                // Count consecutive identical digits
                while (j < result.length() &&
                       result.charAt(j) == ch) {
                    count++;
                    j++;
                }

                // Append count followed by digit
                sb.append(count);
                sb.append(ch);
            }

            result = sb.toString();
        }

        return result;
    }
}