package arrays;

public class containerwithmostwater {
    public static void main(String[] args) {

        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }

    static int maxArea(int[] height){
        int l = 0, r = height.length-1;
        int maxarea = 0;

        while(l < r){
            int width = r - l;
            int h = Math.min(height[l] , height[r]);
            int area =  width * h;

            maxarea = Math.max(maxarea, area);

            if(height[l]< height[r]) {
                l++;
            }
            else{
                r--;
            }
        }
        return maxarea;
    }
}

