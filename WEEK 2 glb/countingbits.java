import java.util.Arrays;
import java.util.Scanner;

public class countingbits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] ans = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i / 2] + (i % 2);
        }

        System.out.println(Arrays.toString(ans));

        sc.close();
    }
}