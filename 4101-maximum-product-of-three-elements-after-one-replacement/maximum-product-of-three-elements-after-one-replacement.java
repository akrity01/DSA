
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        // Sort by absolute value
        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
        }

        Arrays.sort(arr, (a, b) ->
            Long.compare(Math.abs((long)b), Math.abs((long)a))
        );

        // Maximum product using replacement
        long a = arr[0];
        long b = arr[1];

        long ans = Math.abs(a * b) * 100000L;

        // If n >= 4, we can choose three original elements
        // without selecting the replaced index.
        if (n >= 4) {
            Arrays.sort(nums);

            long p1 = (long) nums[n-1] * nums[n-2] * nums[n-3];

            long p2 = (long) nums[0] * nums[1] * nums[n-1];

            ans = Math.max(ans, Math.max(p1, p2));
        }

        return ans;
    }
}
