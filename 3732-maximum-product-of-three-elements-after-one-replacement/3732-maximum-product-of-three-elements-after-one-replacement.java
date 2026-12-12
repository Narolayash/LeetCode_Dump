class Solution {
    public long maxProduct(int[] nums) {
        long max = 0;
        long secondMax = 0;

        for (int num : nums) {
            num = Math.abs(num);
            if (num > max) {
                secondMax = max;
                max = num;
            }
            else if (num > secondMax) {
                secondMax = num;
            }
        }

        

        return max * secondMax * 100000;
    }
}