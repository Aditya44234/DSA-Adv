import java.util.Arrays;

class MoveZeroes {

    public static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static  void moveZeroes(int[] nums) {
        int n = nums.length;
        int insertPos = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                swap(nums, insertPos, i);
                insertPos++;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Move Zeroes");
        int arr[] = { 0, 1, 0, 3, 12 };
        System.out.println(Arrays.toString(arr));
        moveZeroes(arr);
        System.out.println(Arrays.toString(arr));

    }
}