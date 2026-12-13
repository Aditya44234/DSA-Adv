import java.util.Arrays;

class MajorityElement {

      public static int majorityElement(int[] nums) {
        int n=nums.length;
        int candidate=0;
        int cnt=0;
        for(int num:nums){

            if(cnt==0){
                candidate=num;
            }

            if(candidate==num){
                cnt++;
            }else{
                cnt--;
            }
        }
        return candidate;
      }

    public static void main(String[] args) {
        System.out.println("Majority Element");
        int[] arr={2,2,1,1,1,2,2};
        System.out.println(Arrays.toString(arr));
        int ans=majorityElement(arr);
        System.out.println("Answer: "+ans);
    }
}
