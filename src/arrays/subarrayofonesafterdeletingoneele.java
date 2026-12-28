package arrays;

public class subarrayofonesafterdeletingoneele {
    public static void main(String[] args) {
        int nums[] = {0,1,1,1,0,1,1,0,1};
        System.out.println(longestSubarray(nums));
    }

    public static int longestSubarray(int[] nums) {
        int l = 0,  r = 0;
        int zero = 0;
        int maxlen = 0;

        while(r < nums.length){
            if(nums[r] == 0){
                zero++;
            }
            while(zero > 1){
                if(nums[l]== 0){
                    zero--;
                }
                l++;
            }
            maxlen = Math.max(maxlen, r - l);
            r++;
        }
        return maxlen;

    }
}
