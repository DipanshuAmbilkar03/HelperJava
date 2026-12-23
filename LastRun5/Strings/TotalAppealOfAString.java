import java.util.Arrays;

public class TotalAppealOfAString {

    public static long appealSum(String s) {
        int[] last = new int[26];
        long ans = 0;
        long curr = 0;
        Arrays.fill(last, -1);

        // for(int i=1; i<=s.length(); i++) {
        //     Set<Character> set  =new HashSet<>();
        //     for(int j=i-1; j<s.length(); j++) {
        //         set.add(s.charAt(j));

        //         ans += set.size();
        //     }
        // }

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            int posi = last[c];

            curr = curr + i - posi;
            ans += curr;

            last[c] = i;
        }

        return ans;
    }

    public static void main(String[] args) {
        String[] testCases = {
            "abbca",
            "code",
            "a",
            "aa",
            "abc",
            "aba",
            "zzzz"
        };

        for (String s : testCases) {
            System.out.println("s = \"" + s + "\" -> " + appealSum(s));
        }
    }
}
