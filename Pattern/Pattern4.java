public class Pattern4 {
    public static void main(String[] args) {
        // int ascii = 65;
        // System.out.println((char) ascii);
        int rows = 5;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= i; j++) {
                // System.out.print((char) ascii + " ");
                System.out.print((char) (65 + i) + " ");

            }
            // ascii += 1;
            // we need to update outside of inner loop to get next char
            System.out.println();
        }

    }
}
