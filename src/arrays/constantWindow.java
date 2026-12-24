package src.arrays;

public class constantWindow{
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 2, 6, 4, 10};
        int k = 4;

        System.out.println(maxSum(nums, k));
    }

    static int maxSum(int[] nums, int k){
        int l = 0;
        int r = k-1;
        int n =  nums.length;
        int sum = 0;

        for(int i = 0 ; i<=r; i++){
            sum += nums[i];
        }

        int maxSm = sum;
        while(r < n-1){
            sum = sum - nums[l];
            l++;
            r++;
            sum = sum + nums[r];

            maxSm = Math.max(maxSm, sum);
        }
        return maxSm;
    }
}