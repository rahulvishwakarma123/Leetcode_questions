class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate non-decreasing subarray
        // ending at every index.

        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0 && nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 2: Calculate non-decreasing subarray
        // starting at every index.

        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Find the maximum answer.

        int ans = Math.min(n, max(left) + 1);

        for (int i = 1; i < n - 1; i++) {

            // Can we connect left and right?
            if (nums[i - 1] <= nums[i + 1]) {

                int len = left[i - 1] + 1 + right[i + 1];

                ans = Math.max(ans, len);
            }
        }

        return ans;
    }

    private int max(int[] arr) {
        int result = 0;

        for (int num : arr) {
            result = Math.max(result, num);
        }

        return result;
    }
}