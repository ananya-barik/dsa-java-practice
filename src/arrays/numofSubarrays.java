package arrays;
class numofSubarrays{

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 2, 6, 4, 10, 55, 4, 4, 6};
        int k = 3, threshold = 4;

        System.out.println(subarrays(nums, k, threshold));
    }
    static int subarrays(int[] arr, int k, int threshold) {
        int l = 0 , r = k-1;
        int count = 0;
        int sum = 0;

        for(int i = 0; i<= r ; i++){
            sum +=arr[i];
        }
        int avg = sum/k;

        if(avg >= threshold){
            count++;
        }

        while(r < arr.length-1){
            sum -= arr[l];
            l++;
            r++;
            sum+= arr[r];

            avg = sum/k;

            if(avg >= threshold){
            count++;
        }
        }
        return count;
    }
}