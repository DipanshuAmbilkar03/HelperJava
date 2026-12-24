public class BulbSwitcher {

    public static int bulbSwitch(int n) {
        // return (n > 0) ? 1 : 0;

        return (int) Math.sqrt(n);
    }

    public static void main(String[] args) {
        int[] testCases = {3, 0, 1, 4, 9, 16, 1000000};

        for (int n : testCases) {
            System.out.println("n = " + n + " -> " + bulbSwitch(n));
        }
    }
}
