package arrays;

public class firstmissingpositive {
    public static void main(String[] args) {
        int[] nums = {1, 2, 0};

        System.out.println(firstMissingPositive(nums));
    }

    public static int firstMissingPositive(int[] nums) {
        
        for(int i =0; i<nums.length; i++){
            while(
                nums[i] >= 1 &&
                nums[i]<=nums.length &&
                nums[i]!= nums[nums[i]-1]){
                    
                    int correctidx = nums[i] - 1;

                    int temp = nums[i];
                    nums[i] = nums[correctidx];
                    nums[correctidx] = temp;
            }
        }

        for(int i = 0; i < nums.length; i++){
            if(nums[i] != i+1){
                return i+1;
            }
        }
        return nums.length+1;
    }
}
