import java.util.Arrays;

public class MinimumAverageDifference {

    public static int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long total = 0;
        long prefixSum = 0;
        long minDiff = Integer.MAX_VALUE;

        for (int num : nums) total += num;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long suffixSum = total - prefixSum;
            long prefixAvg = prefixSum / (i + 1);
            long suffixAvg = (i == n - 1) ? 0 : suffixSum / (n - i - 1);

            long avgDiff = Math.abs(prefixAvg - suffixAvg);

            if (avgDiff < minDiff) {
                minDiff = avgDiff;
                ans = i;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {2, 5, 3, 9, 5, 3},
            {0},
            {4, 2, 0},
            {1, 2},
            {100000, 100000, 100000},
            {1, 2, 3, 4, 5},
            {0, 0, 0},
            {1}
        };

        for (int[] nums : testCases) {
            System.out.println("nums = " + Arrays.toString(nums) + " -> " + minimumAverageDifference(nums));
        }
    }
}
