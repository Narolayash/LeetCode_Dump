class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;
        for (int i=0; i<n; i++) {
            totalSum += nums[i];
        }

        long leftSum = 0;
        int minIndex = 0;
        long minAvg = Long.MAX_VALUE;

        for (int i=0; i<n; i++) {
            leftSum += nums[i];
            totalSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = i != n - 1 ? totalSum / (n - i - 1) : 0;

            long diffAvg = Math.abs(leftAvg - rightAvg);

            if (diffAvg == 0) return i;

            if (diffAvg < minAvg) {
                minAvg = diffAvg;
                minIndex = i;
            }
        }

        return minIndex;
    }
}