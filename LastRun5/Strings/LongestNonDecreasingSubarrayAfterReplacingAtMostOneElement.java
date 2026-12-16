import java.util.Arrays;

public class LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement {

    public static int longestSubarray(int[] nums) {
        // return bruteForce(nums);

        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int ans = 1;
        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }

            ans = Math.max(ans, left[i]);
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);
            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);

            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }

    private static int bruteForce(int[] nums) {
        int n = nums.length;
        int ans = count(nums);
        // int leftVal = nums[left];
        // int rightVal = nums[right];
        for (int i = 0; i < n; i++) {
            // Arrays.copyOf(nums,originalArr);
            int originalNum = nums[i];
            if (i > 0) {
                nums[i] = nums[i - 1];
                ans = Math.max(ans, count(nums));
            }

            if (i < n - 1) {
                nums[i] = nums[i + 1];
                ans = Math.max(ans, count(nums));
            }

            nums[i] = originalNum;
        }

        return ans;
    }

    private static int count(int[] nums) {
        int count = 1;
        int ans = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] >= nums[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            ans = Math.max(count, ans);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {1, 2, 3, 1, 2},
            {2, 2, 2, 2, 2},
            {1},
            {5, 4, 3, 2, 1},
            {3, 1, 2, 3, 4},
            {1, 1, 2, 1, 1},
            {4, 1, 1, 1, 2},
            {1, 2},
            {2, 1},
            {1000000000, -1000000000, 1000000000}
        };

        for (int[] nums : testCases) {
            System.out.println("nums = " + Arrays.toString(nums) + " -> " + longestSubarray(nums));
        }
    }
}
