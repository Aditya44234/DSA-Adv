import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mymap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int com = target - nums[i];

            if (mymap.containsKey(com)) {
                return new int[] { mymap.get(com), i };
            }
            mymap.put(nums[i], i);
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        System.out.println("Two Sum");

        int[] myArr = { 3, -4, 8, 3, 11 };
        int ans[] = twoSum(myArr, 6);
        System.out.println("Answer is : " + Arrays.toString(ans));
    }
}