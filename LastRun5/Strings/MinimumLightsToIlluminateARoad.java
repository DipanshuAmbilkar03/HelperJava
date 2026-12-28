import java.util.Arrays;

public class MinimumLightsToIlluminateARoad {

    public static int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)] += 1;
                diff[Math.min(n, i + v + 1)] -= 1;
            }
        }

        diff[n] += 1;

        int isLit = 0, len = 0, ans = 0;
        for (int i = 0; i <= n; i++) {
            isLit += diff[i];

            if (isLit > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {0, 0, 0, 0},
            {0, 0, 0, 2, 0},
            {0},
            {1},
            {0, 1, 0, 1, 0},
            {3, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0},
            {2, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0}
        };

        for (int[] lights : testCases) {
            System.out.println("lights = " + Arrays.toString(lights) + " -> " + minLights(lights));
        }
    }
}
