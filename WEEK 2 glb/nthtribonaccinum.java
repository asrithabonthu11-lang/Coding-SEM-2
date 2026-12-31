import java.util.Scanner;

public class nthtribonaccinum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = 0;
        int b = 1;
        int c = 1;

        if (n == 0) {
            System.out.println(0);
        } else if (n == 1 || n == 2) {
            System.out.println(1);
        } else {
            for (int i = 3; i <= n; i++) {
                int d = a + b + c;

                a = b;
                b = c;
                c = d;
            }

            System.out.println(c);
        }

        sc.close();
    }
}