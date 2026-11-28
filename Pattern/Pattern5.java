public class Pattern5 {
    public static void main(String[] args) {
        int n = 5;
        // int ascii = 65;
        for (int i = 0; i < n; i++) {
            for (int j = i; j <= 2 * i; j++) {
                System.out.print((char) (65 + j) + " ");

                // it is pattern of
                // 0
                // 1 2
                // 2 3 4
                // 3 4 5 6
            }

            System.out.println();
        }
    }
}
