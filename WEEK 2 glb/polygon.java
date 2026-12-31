import java.util.Scanner;

public class polygon{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long mod = 1000000007L;

        long total = 1;

        // Calculate 2^n
        for (int i = 0; i < n; i++) {
            total = (total * 2) % mod;
        }

        // Subtract the 2 movements without collision
        long ans = (total - 2 + mod) % mod;

        System.out.println(ans);

        sc.close();
    }
}