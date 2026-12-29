package arrays;

public class linearsearch {
    public static void main(String[] args) {
        int[] arr = {18, 12, 9, 14, 77, 50};
        int k = 14;
        System.out.println(linear_search(arr, k));

    }

    public static int linear_search(int[] arr, int k){
        for(int i = 0 ; i < arr.length; i++){
            if(arr[i] == k){
                return i;
            }
        }
        return -1;
    }
}
