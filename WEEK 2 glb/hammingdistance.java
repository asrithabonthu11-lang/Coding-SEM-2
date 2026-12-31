import java.util.Scanner;

public class hammingdistance{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        int xor = x ^ y;
        int count = 0;

        while (xor > 0) {
            if (xor % 2 == 1) {
                count++;
            }
            xor = xor / 2;
        }

        System.out.println(count);

        sc.close();
    }
}