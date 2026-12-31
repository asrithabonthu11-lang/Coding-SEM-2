import java.util.Scanner;

public class numof1digit{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long count = 0;

        for (long i = 1; i <= n; i *= 10) {
            long divider = i * 10;

            long quotient = n / divider;
            long remainder = n % divider;

            count += quotient * i;

            if (remainder >= i) {
                count += Math.min(remainder - i + 1, i);
            }
        }

        System.out.println(count);

        sc.close();
    }
}