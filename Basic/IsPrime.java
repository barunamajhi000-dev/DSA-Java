
public class IsPrime {
    public static void main(String[] args) {
        int n = 8;
        System.out.println(n + " is a Prime number : " + isprime(n));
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