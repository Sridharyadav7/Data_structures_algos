class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                int digit = c - '0';

                if (digit > max) {
                    max2 = max;
                    max = digit;
                }
                else if (digit > max2 && digit < max) {
                    max2 = digit;
                }
            }
        }

        if (max == max2 || max2 == Integer.MIN_VALUE) {
            return -1;
        }

        return max2;
    }
}