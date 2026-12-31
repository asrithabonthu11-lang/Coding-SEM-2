import java.util.Scanner;

public class superpow{

    public static int superPow(int a, int[] b) {
        int mod = 1337;
        int result = 1;

        a = a % mod;

        for (int i = 0; i < b.length; i++) {
            result = (powMod(result, 10, mod) * powMod(a, b[i], mod)) % mod;
        }

        return result;
    }

    public static int powMod(int a, int b, int mod) {
        int result = 1;

        while (b > 0) {
            result = (result * a) % mod;
            b--;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int n = sc.nextInt();

        int[] b = new int[n];

        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        System.out.println(superPow(a, b));

        sc.close();
    }
}