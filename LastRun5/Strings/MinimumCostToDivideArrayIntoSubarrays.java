import java.util.Arrays;

public class MinimumCostToDivideArrayIntoSubarrays {

    public static long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] num = new long[n + 1];
        long[] c = new long[n + 1];
        long[] ans = new long[n + 1];

        Arrays.fill(ans, Long.MAX_VALUE);
        ans[0] = 0;

        for (int i = 1; i <= n; i++) {
            num[i] = num[i - 1] + nums[i - 1];
            c[i] = c[i - 1] + cost[i - 1];
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long val = ans[j] + num[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
                ans[i] = Math.min(ans[i], val);
            }
        }

        return ans[n];
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 1, 4};
        int[] cost1 = {4, 6, 6};
        System.out.println("nums = " + Arrays.toString(nums1) + ", cost = " + Arrays.toString(cost1)
                + ", k = 1 -> " + minimumCost(nums1, cost1, 1));

        int[] nums2 = {4, 8, 5, 1, 14, 2, 2, 12, 1};
        int[] cost2 = {7, 2, 8, 4, 2, 2, 1, 1, 2};
        System.out.println("nums = " + Arrays.toString(nums2) + ", cost = " + Arrays.toString(cost2)
                + ", k = 7 -> " + minimumCost(nums2, cost2, 7));

        int[] nums3 = {5};
        int[] cost3 = {10};
        System.out.println("nums = " + Arrays.toString(nums3) + ", cost = " + Arrays.toString(cost3)
                + ", k = 3 -> " + minimumCost(nums3, cost3, 3));

        int[] nums4 = {1, 2};
        int[] cost4 = {3, 4};
        System.out.println("nums = " + Arrays.toString(nums4) + ", cost = " + Arrays.toString(cost4)
                + ", k = 1 -> " + minimumCost(nums4, cost4, 1));

        int[] nums5 = {2, 2, 2};
        int[] cost5 = {1, 1, 1};
        System.out.println("nums = " + Arrays.toString(nums5) + ", cost = " + Arrays.toString(cost5)
                + ", k = 5 -> " + minimumCost(nums5, cost5, 5));

        int[] nums6 = {1, 1, 1, 1};
        int[] cost6 = {1, 1, 1, 1};
        System.out.println("nums = " + Arrays.toString(nums6) + ", cost = " + Arrays.toString(cost6)
                + ", k = 1 -> " + minimumCost(nums6, cost6, 1));
    }
}
