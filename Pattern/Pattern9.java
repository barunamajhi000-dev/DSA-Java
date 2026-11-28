public class Pattern9 {
    public static void main(String[] args) {
        int n = 4;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (n - (i + 1)); j++) {
                System.out.print("*" + " ");
            }
            for (int j = i; j < 2 * i + 1; j++) {
                System.out.print(j + 1 + " ");
            }
            for (int k = 2 * i; k > i; k--) {
                System.out.print(k + " ");
            }

            System.out.println();
        }
    }
}
