
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;

        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        double maxSum = sum;

        int ft = 0;
        int lst = k;

        while (lst < nums.length) {
            sum = sum - nums[ft] + nums[lst];

            maxSum = Math.max(maxSum, sum);

            ft++;
            lst++;
        }

        return maxSum / k;
    }
}
