package arrays;

public class Minimumsizesubarraysum {
    public static void main(String[] args) {
        int []nums = {2,3,1,2,4,3};
        int target = 7;

        System.out.println(minSubArrayLen(target, nums));

    }
    static int minSubArrayLen(int target, int[] nums) {
        int left = 0, right = 0;
        int sum = 0;
        int minlen = Integer.MAX_VALUE;

        while(right < nums.length || sum >= target){
            if(sum >= target){
                minlen = Math.min(minlen, right-left);
                sum-=nums[left];
                left++;
            }
            else{
                sum += nums[right];
                right++;
            }
        }
        return minlen == Integer.MAX_VALUE ? 0 : minlen;
    }
}
