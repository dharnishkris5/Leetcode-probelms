class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        right[n - 1] = 1;
        right[n - 2] = 2;

        int ans = 2;

        for (int i = 2; i < n; i++) {
            long d1 = (long) nums[i - 1] - nums[i - 2];
            long d2 = (long) nums[i] - nums[i - 1];
            left[i] = (d1 == d2) ? left[i - 1] + 1 : 2;
            ans = Math.max(ans, Math.max(left[i], left[i - 1] + 1));
        }

        for (int i = n - 3; i >= 0; i--) {
            long d1 = (long) nums[i + 1] - nums[i];
            long d2 = (long) nums[i + 2] - nums[i + 1];
            right[i] = (d1 == d2) ? right[i + 1] + 1 : 2;
            ans = Math.max(ans, right[i + 1] + 1);
        }

        for (int i = 1; i < n - 1; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;
                int leftLen = (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int rightLen = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}