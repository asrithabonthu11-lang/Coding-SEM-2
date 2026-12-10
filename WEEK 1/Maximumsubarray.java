
public class Maximumsubarray {

    public static int maxSubArray(int[] nums) {

        int sum = nums[0];
        int best = nums[0];

        for (int i = 1; i < nums.length; i++) {

            sum = Math.max(nums[i], sum + nums[i]);

            best = Math.max(best, sum);
        }

        return best;
    }

    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(maxSubArray(nums));
    }
}
