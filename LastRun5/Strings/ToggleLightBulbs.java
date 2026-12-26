import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ToggleLightBulbs {

    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // return solution1(bulbs);
        // return solution2(bulbs);
        return solution3(bulbs);
    }

    private static List<Integer> solution1(List<Integer> bulbs) {
        Set<Integer> set = new TreeSet<>();
        for (int i : bulbs) {
            if (set.contains(i)) {
                set.remove(i);
            } else {
                set.add(i);
            }
        }
        bulbs = new ArrayList<>();
        for (int i : set) {
            bulbs.add(i);
        }

        return bulbs;
    }

    private static List<Integer> solution2(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        int[] ans = new int[101];
        Arrays.fill(ans, 1);

        for (int i : bulbs) {
            if (ans[i] == 1) ans[i] = 0;
            else ans[i] = 1;
        }

        ans[0] = -1;

        for (int i = 1; i <= 100; i++) {
            if (ans[i] == 0) list.add(i);
        }

        return list;
    }

    private static List<Integer> solution3(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean[] ans = new boolean[101];

        for (int i : bulbs) {
            ans[i] = !ans[i];
        }

        for (int i = 1; i <= 100; i++) {
            if (ans[i]) list.add(i);
        }

        return list;
    }

    public static void main(String[] args) {
        List<List<Integer>> testCases = Arrays.asList(
            Arrays.asList(10, 30, 20, 10),
            Arrays.asList(100, 100),
            Arrays.asList(1),
            Arrays.asList(1, 1),
            Arrays.asList(2, 1, 2, 3, 3, 1),
            Arrays.asList(5, 5, 5),
            Arrays.asList(1, 100),
            Arrays.asList(100),
            Arrays.asList(7, 3, 7, 3, 7),
            Arrays.asList(50, 20, 50, 10, 20)
        );

        for (List<Integer> bulbs : testCases) {
            System.out.println("bulbs = " + bulbs + " -> " + toggleLightBulbs(bulbs));
        }
    }
}
