public class DiamondPattern {
    public static void main(String[] args) {
        int n = 5;
        int mid = n / 2 + 1;
        // first half
        for (int i = 1; i <= mid; i++) {
            // spaces
            for (int j = 1; j <= mid - i; j++) {
                System.out.print("_ ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // second half
        for (int i = mid - 1; i >= 1; i--) {
            // spaces
            for (int j = 1; j <= mid - i; j++) {
                System.out.print("_ ");
            }
            // stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
