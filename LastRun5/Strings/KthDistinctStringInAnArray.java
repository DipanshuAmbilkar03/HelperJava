import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KthDistinctStringInAnArray {

    public static String kthDistinct(String[] arr, int k) {
        // Set<String> set = new HashSet<>();
        // int[] freq = new int[26];

        // return sol1(arr,k);
        return sol2(arr, k);
    }

    static String sol1(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];
            boolean unique = true;
            // list.add(s);
            for (int j = 0; j < arr.length; j++) {
                if (j == i) continue;
                if (arr[j].equals(s)) {
                    unique = false;
                    break;
                }

            }
            if (unique) list.add(s);
        }

        if (list.size() < k) return "";

        return list.get(k - 1);
    }

    static String sol2(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) freq.put(s, freq.getOrDefault(s, 0) + 1);
        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }

    public static void main(String[] args) {
        String[][] arrs = {
            {"d", "b", "c", "b", "c", "a"},
            {"aaa", "aa", "a"},
            {"a", "b", "a"},
            {"a", "b", "c"},
            {"a", "a", "b"},
            {"1", "2", "1", "3"},
            {"a"},
            {"a"},
            {"z", "z"}
        };
        int[] ks = {2, 1, 3, 2, 1, 2, 1, 2, 1};

        for (int i = 0; i < arrs.length; i++) {
            System.out.println("arr = \"" + String.join(",", arrs[i]) + "\", k = " + ks[i]
                    + " -> \"" + kthDistinct(arrs[i], ks[i]) + "\"");
        }
    }
}
