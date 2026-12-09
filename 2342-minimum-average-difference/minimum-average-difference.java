
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate total sum
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        // Step 2: Initialize variables
        long leftSum = 0;
        long minDifference = Long.MAX_VALUE;

        int answer = 0;

        // Step 3: Check every index
        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            // Sum of elements on the right
            long rightSum = totalSum - leftSum;

            // Average of left portion
            long leftAverage = leftSum / (i + 1);

            // Average of right portion
            long rightAverage = 0;

            if (i != n - 1) {
                rightAverage = rightSum / (n - i - 1);
            }

            // Absolute difference
            long difference = Math.abs(leftAverage - rightAverage);

            // Update only if strictly smaller
            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}
