public class PrimeNumberInRange {
    public static void main(String[] args) {
        primeNumberInRange(1, 20);
    }

    static void primeNumberInRange(int start, int end) {
        for (int i = start; i <= end; i++) {
            if (isprime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    static boolean isprime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
