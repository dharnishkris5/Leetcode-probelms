class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0;
        long rightSum = 0;

        for (int num : nums) {
            rightSum += num;
        }

        int ans = 0;
        long minDiff = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            int rightCount = n - i - 1;
            long rightAvg = (rightCount == 0) ? 0 : rightSum / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}