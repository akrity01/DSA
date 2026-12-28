class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = (int) Math.max(0L, (long)i - lights[i]);
                int right = (int) Math.min(n - 1L, (long)i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Find uncovered continuous groups
        int count = 0;
        int active = 0;
        int len = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            if (active == 0) {
                len++;
            } else {
                count += (len + 2) / 3;
                len = 0;
            }
        }

        // Handle the last uncovered group
        count += (len + 2) / 3;

        return count;
    }
}