public class FindCenterOfStarGraph {

    public static int findCenter(int[][] edges) {
        // Map<Integer,Integer> m = new TreeMap<>();
        // for(int[] i: edges) {
        //     int s = i[0];
        //     int e = i[1];

        //     m.put(s,m.getOrDefault(s,0)+1);
        //     m.put(e,m.getOrDefault(e,0)+1);
        // }

        // for(int key : m.keySet()) {
        //     if(m.get(key) == edges.length) {
        //         return key;
        //     }
        // }

        // return -1;

        int first = edges[0][0];
        int second = edges[0][1];
        int third = edges[1][0];
        int forth = edges[1][1];

        if (first == third || first == forth) {
            return first;
        } else {
            return second;
        }
    }

    public static void main(String[] args) {
        int[][][] testCases = {
            {{1, 2}, {2, 3}, {4, 2}},
            {{1, 2}, {5, 1}, {1, 3}, {1, 4}},
            {{1, 2}, {2, 3}},
            {{2, 1}, {2, 3}, {2, 4}, {2, 5}},
            {{1, 2}, {3, 1}},
            {{10, 20}, {20, 30}, {40, 20}, {20, 50}},
            {{5, 1}, {5, 2}, {5, 3}, {5, 4}},
            {{3, 7}, {7, 9}}
        };

        for (int[][] edges : testCases) {
            System.out.println("edges = " + java.util.Arrays.deepToString(edges) + " -> " + findCenter(edges));
        }
    }
}
