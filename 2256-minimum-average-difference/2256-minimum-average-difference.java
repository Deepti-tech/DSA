class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long sum = 0;

        for (int num : nums) {
            sum += num;
        }

        long prefix = 0;
        long min = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {

            prefix += nums[i];

            long a = prefix / (i + 1);

            long b = (i != n - 1)
                ? (sum - prefix) / (n - i - 1)
                : 0;

            long diff = Math.abs(a - b);

            if (diff < min) {
                min = diff;
                index = i;
            }
        }

        return index;
    }
}