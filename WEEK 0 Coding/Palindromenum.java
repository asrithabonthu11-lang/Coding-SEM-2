 
import java.util.Scanner;

public class Palindromenum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            int n = i, rev = 0;

            while (n > 0) {
                int digit = n % 10;
                rev = rev * 10 + digit;
                n = n / 10;
            }

            if (i == rev) {
                System.out.print(i + " ");
            }
        }
    }
}
