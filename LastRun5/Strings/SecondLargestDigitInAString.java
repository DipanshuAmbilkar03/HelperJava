public class SecondLargestDigitInAString {

    public static int secondHighest(String s) {
        int lar = -1, sml = -1;
        for (char c : s.toCharArray()) {

            if (Character.isDigit(c)) {
                int num = c - '0';

                if (num > lar) {
                    sml = lar;
                    lar = num;
                } else if (num > sml && num != lar) {
                    sml = num;
                }
            }
        }

        return sml;
    }

    public static void main(String[] args) {
        String[] testCases = {
            "dfa12321afd",
            "abc1111",
            "ck077",
            "abc",
            "123456789",
            "112233",
            "999",
            "0",
            "0123456789"
        };

        for (String s : testCases) {
            System.out.println("s = \"" + s + "\" -> " + secondHighest(s));
        }
    }
}
