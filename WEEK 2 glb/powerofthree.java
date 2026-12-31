import java.util.Scanner;

public class powerofthree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n > 0 && 1162261467 % n == 0) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        sc.close();
    }
}