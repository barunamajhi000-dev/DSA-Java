public class ButterFly {
    public static void main(String[] args) {
        int n = 20;
        // first half
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < 2 * n; j++) {
                // System.out.print("* ");
                if (j < i + 1 || j >= (2 * n - (i + 1))) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        // second half
        int mid = n - 1;
        for (int i = 0; i < mid; i++) {
            for (int j = 0; j < 2 * n; j++) {
                if (j < mid - i || j > mid + 1 + i) {
                    System.out.print("* ");

                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
