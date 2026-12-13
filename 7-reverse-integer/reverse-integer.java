
class Solution {
    public int reverse(int x) {

        int rev = 0;

        while (x != 0) {

            // Extract last digit
            int digit = x % 10;

            // Remove last digit
            x = x / 10;

            // Check positive overflow
            if (rev > Integer.MAX_VALUE / 10 ||
               (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check negative overflow
            if (rev < Integer.MIN_VALUE / 10 ||
               (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            // Append digit to reversed number
            rev = rev * 10 + digit;
        }

        return rev;
    }
}
