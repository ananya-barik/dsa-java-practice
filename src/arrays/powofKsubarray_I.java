package arrays;
import java.util.Arrays;


public class powofKsubarray_I {

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4, 3, 2, 5};
        int k = 3;

        System.out.println(Arrays.toString(resultsArray(nums, k)));
    }

    static int[] resultsArray(int[] nums, int k) {

        int n = nums.length;
        int[] result = new int[n - k + 1];

        int l = 0, r = k - 1;
        boolean consecutive = true;
        int j = 0;

        while (r < n) {

            consecutive = true;

            for (int i = l; i < r; i++) {

                if (nums[i + 1] == nums[i] + 1) {
                    consecutive = true;
                } else {
                    consecutive = false;
                    break;
                }
            }

            if (consecutive) {
                result[j] = nums[r];
            } else {
                result[j] = -1;
            }

            j++;
            l++;
            r++;
        }

        return result;
    }
}
