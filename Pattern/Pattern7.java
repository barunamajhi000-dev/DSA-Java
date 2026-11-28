public class Pattern7 {
    public static void main(String[] args) {
        int n = 10;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (n - (i + 1)); j++) {
                System.out.print("_" + " ");
            }
            for (int k = 1; k <= (i + 1); k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}
