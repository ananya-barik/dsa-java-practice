package src.arrays;

public class missingNumbers {
    public static int missingNumber(int[] nums) {
        int n = nums.length;
        long e_sum = (long) n*(n+1)/2;
        long sum =0 ;

        for(int i = 0; i< n; i++){
            sum = sum+nums[i];
        }

        return (int)(e_sum - sum);

    }

    public static void main(String[] args) {
        int[] nums = {1, 0, 3};
        System.out.println("Missing number: " + missingNumber(nums));
    }
}