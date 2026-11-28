import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);
        //  -1 0 2 0 1

        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int j = i + 1;
            int k = n - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else {
                    ans.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;

                    while (j < k && nums[j] == nums[j - 1]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                }
            }

        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {-1, 0, 1, 2, -1, -4},
            {0, 1, 1},
            {0, 0, 0},
            {0, 0, 0, 0},
            {-1, 0, 1, 2, -1, -4, -2, -3, 3, 0, 4},
            {1, 2, -2, -1},
            {-2, 0, 1, 1, 2},
            {}
        };

        for (int[] nums : testCases) {
            System.out.println("nums = " + Arrays.toString(nums));
            System.out.println("Output : " + threeSum(nums));
            System.out.println();
        }
    }
}
