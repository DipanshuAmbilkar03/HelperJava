public class BulbSwitcherII {

    public static int flipLights(int n, int presses) {
        if (presses == 0) return 1;
        if (n == 1) return 2;
        if (n == 2) return presses == 1 ? 3 : 4;
        if (presses == 1) return 4;
        if (presses == 2) return 7;
        return 8;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {1, 1},
            {2, 1},
            {3, 1},
            {1, 0},
            {2, 2},
            {3, 2},
            {3, 3},
            {1, 5},
            {2, 3},
            {4, 1},
            {1000, 1000}
        };

        for (int[] tc : testCases) {
            System.out.println("n = " + tc[0] + ", presses = " + tc[1] + " -> " + flipLights(tc[0], tc[1]));
        }
    }
}

// class Solution {
//     Set<String> set = new HashSet<>();
//
//     public int flipLights(int n, int presses) {
//         char[] bulbs = new char[n];
//         Arrays.fill(bulbs, '1');
//         solve(bulbs, presses);
//         return set.size();
//     }
//
//     private void solve(char[] bulbs, int presses) {
//         if(presses == 0) {
//             set.add(new String(bulbs));
//             return;
//         }
//
//         for(int i=1; i<=4; i++) {
//             flip(bulbs, i);
//             solve(bulbs, presses-1);
//             flip(bulbs, i);
//         }
//     }
//
//     private void flip(char[] bulbs, int button) {
//         for(int i=0; i<bulbs.length; i++) {
//             int j = i + 1;
//
//             if(button == 1 ||
//                (button == 2 && j % 2 == 0) ||
//                (button == 3 && j % 2 == 1) ||
//                (button == 4 && j % 3 == 1)) {
//                 bulbs[i] = bulbs[i] == '1' ? '0' : '1';
//             }
//         }
//     }
// }

// ---------------------------------------------------------------------------------------

// class Solution {
//     public int flipLights(int n, int presses) {
//         n = Math.min(n, 6);
//         Set<String> set = new HashSet<>();
//
//         for(int mask=0; mask<16; mask++) {
//             int count = Integer.bitCount(mask);
//
//             if(count > presses || (presses-count)%2 != 0) {
//                 continue;
//             }
//
//             StringBuilder sb = new StringBuilder();
//
//             for(int i=1; i<=n; i++) {
//                 int bulb = 1;
//
//                 if((mask & 1) != 0) bulb ^= 1;
//                 if((mask & 2) != 0 && i%2 == 0) bulb ^= 1;
//                 if((mask & 4) != 0 && i%2 == 1) bulb ^= 1;
//                 if((mask & 8) != 0 && i%3 == 1) bulb ^= 1;
//
//                 sb.append(bulb);
//             }
//
//             set.add(sb.toString());
//         }
//
//         return set.size();
//     }
// }
