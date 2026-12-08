class RemoveDuplicatesFromSortedArray {

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0)
            return 0;
        int n = nums.length - 1;
        int slow = 0, fast = 1;

        for (int i = 0; i < n; i++) {
            if (nums[fast] != nums[slow]) {
                nums[slow + 1] = nums[fast];
                slow++;
            }
            fast++;
        }
        return slow + 1;
    }

    public static void main(String[] args) {
        System.out.println("Remove Duplicates from Sorted Array");
        int[] arr = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        int ans = removeDuplicates(arr);
        System.out.println("Answer : " + ans);
    }
}
