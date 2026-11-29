public class HollowDiamondPattern {
    public static void main(String[] args) {
        int n = 5;
        // first half
        for (int i = 0; i < n; i++) {

            // spaces
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print("_ ");
            }
            // stars
            for (int j = 0; j < 2 * i + 1; j++) {
                if (j == 0 || j == 2 * i) {

                    System.out.print("* ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }

        // second half
        for (int i = 1; i < n; i++) {
            // spaces
            for (int j = 0; j < i; j++) {
                System.out.print("_ ");
            }
            // stars
            for (int j = 0; j < (2 * (n - i) - 1); j++) {
                if (j == 0 || j == (2 * (n - i) - 2)) {

                    System.out.print("* ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }
}
