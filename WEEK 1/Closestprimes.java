
public class Closestprimes {

    public static void main(String[] args) {

        int left = 10;
        int right = 19;

        int first = -1;
        int second = -1;

        int prev = -1;
        int minDiff = Integer.MAX_VALUE;

        for (int i = left; i <= right; i++) {

            boolean prime = true;

            if (i < 2) {
                prime = false;
            } else {
                for (int j = 2; j <= Math.sqrt(i); j++) {
                    if (i % j == 0) {
                        prime = false;
                        break;
                    }
                }
            }

            if (prime) {

                if (prev != -1 && i - prev < minDiff) {

                    minDiff = i - prev;
                    first = prev;
                    second = i;
                }

                prev = i;
            }
        }

        System.out.println("[" + first + ", " + second + "]");
    }
}
