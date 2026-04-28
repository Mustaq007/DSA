
//Added Some comments to the code for better understanding
public class SquareOfSortedArray {

    public static int[] sortedSquares(int[] nums) {

        int right = nums.length-1;
        int left = 0;
        int[] result = new int[nums.length];
        int r = nums.length-1;

        while(left<=right){
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if(leftSquare>rightSquare){
               result[r] =  leftSquare;
                left++;
            }else{
                result[r] =  rightSquare;
                right--;
            }
            System.out.println(result[r]);
            r--;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {-4,-1,0,3,10};
        sortedSquares(arr);


    }



}