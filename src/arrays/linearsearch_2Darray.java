package arrays;

import java.util.Arrays;

public class linearsearch_2Darray {
    public static void main(String[] args) {
        int[][] arr = {
            {23,33,43,25},
            {34, 67, 45, 78},
            {90, 11, 17}
        };

        int target = 67;

        System.out.println(Arrays.toString(search(arr, target)));
    }

    static int[] search(int[] [] arr, int target){
        for(int r=0; r < arr.length; r++){
            for(int c=0; c<arr[r].length; c++){
                if(arr[r][c] == target){
                    return new int[] {r, c};
                }
            }
        }
        return new int[] {-1, -1};
    }
}
