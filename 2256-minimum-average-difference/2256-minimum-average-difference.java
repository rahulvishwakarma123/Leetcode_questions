class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];

        // [2,  5,  3,  9,  5,  3] -> nums
        // [2,  7, 10,  19, 24, 27] -> prefix
        //  i

        prefix[0] = nums[0];
        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }
        int ans = -1;
        long minimum_avg = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            long left_sum = prefix[i];
            int divisor_1 = i + 1;
            long right_sum = prefix[n-1] - prefix[i];
            int divisor_2 = n - i - 1;
            long avg_1 = left_sum / divisor_1;
            long avg_2 = divisor_2 == 0 ? 0 : right_sum / divisor_2;

            long avg_diff = Math.abs(avg_1 - avg_2);
            // System.out.print(avg_diff + ",");
            if(avg_diff < minimum_avg){
                minimum_avg = avg_diff;
                ans = i;
            }
        }

        return ans;
    }
}