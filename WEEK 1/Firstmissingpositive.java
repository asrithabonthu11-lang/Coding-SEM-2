
public class Firstmissingpositive {

    public static void main(String[] args) {

        int[] nums = {3, 4, -1, 1};

        int i = 0;

        while (i < nums.length) {

            int correct = nums[i] - 1;

            if (nums[i] > 0 && nums[i] <= nums.length &&
                nums[i] != nums[correct]) {

                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;

            } else {
                i++;
            }
        }

        int ans = nums.length + 1;

        for (int j = 0; j < nums.length; j++) {

            if (nums[j] != j + 1) {
                ans = j + 1;
               break;
            }
        }
        System.out.println(ans);
    }
}