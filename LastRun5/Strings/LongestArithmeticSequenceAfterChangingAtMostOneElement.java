import java.util.Arrays;

public class LongestArithmeticSequenceAfterChangingAtMostOneElement {

    public static int longestArithmetic(int[] nums) {
        // return bruteForce(nums);

        int n = nums.length;
        int ans = 2;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }

            ans = Math.max(ans, left[i]);
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];

                if (gap % 2 != 0) continue;

                int diff = gap / 2;

                int l = 1;
                int r = 1;

                if (i >= 2 && nums[i - 1] - nums[i - 2] == diff) {
                    l = left[i - 1];
                }

                if (i < n - 2 && nums[i + 2] - nums[i + 1] == diff) {
                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }

    private static int bruteForce(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
        }

        int ans = checkseq(nums);

        for (int i = 0; i < n; i++) {
            int saveNum = arr[i];
            if (i >= 2) {
                arr[i] = 2 * arr[i - 1] - arr[i - 2];
                ans = Math.max(ans, checkseq(arr));
            }

            if (i < n - 2) {
                arr[i] = 2 * arr[i + 1] - arr[i + 2];
                ans = Math.max(ans, checkseq(arr));
            }

            if (i > 0 && i < n - 1) {
                if ((arr[i - 1] + arr[i + 1] % 2 == 0)) {
                    arr[i] = (arr[i - 1] + arr[i + 1]) / 2;
                    ans = Math.max(ans, checkseq(arr));
                }
            }

            arr[i] = saveNum;
        }

        return ans;
    }

    private static int checkseq(int[] nums) {
        if (nums.length < 2) return 2;
        int count = 2;
        int ans = 2;
        int n = nums.length;
        for (int i = 2; i < n; i++) {
            int prev = nums[i] - nums[i - 1];
            int curr = nums[i - 1] - nums[i - 2];
            if (prev == curr) count++;
            else count = 2;

            ans = Math.max(ans, count);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {9, 7, 5, 10, 1},
            {1, 2, 6, 7},
            {4, 4, 4, 4},
            {1, 2, 3, 4, 5},
            {1, 3, 5, 7},
            {10, 20, 30, 15},
            {1, 100, 2, 3},
            {2, 4, 8, 10},
            {9, 7, 5, 3, 1},
            {1, 2, 4, 8, 16},
            {1, 5, 9, 13, 20}
        };

        for (int[] nums : testCases) {
            System.out.println("nums = " + Arrays.toString(nums) + " -> " + longestArithmetic(nums));
        }
    }
}
