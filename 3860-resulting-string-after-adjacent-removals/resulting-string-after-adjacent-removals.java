
class Solution {

    public String resultingString(String s) {

        int n = s.length();

        // Character array used as a stack
        char[] stack = new char[n];

        // Number of characters currently in stack
        int top = 0;

        // Traverse the input string
        for (int i = 0; i < n; i++) {

            char current = s.charAt(i);

            // Check whether current and stack top are consecutive
            if (top > 0 &&
                isConsecutive(stack[top - 1], current)) {

                // Remove the previous character
                top--;

            } else {

                // Push current character
                stack[top] = current;
                top++;
            }
        }

        // Convert remaining stack characters into a string
        return new String(stack, 0, top);
    }

    private boolean isConsecutive(char a, char b) {

        int difference = Math.abs(a - b);

        return difference == 1 || difference == 25;
    }
}
