import java.util.Arrays;

public class Thirdnum {
    public static void main(String args[]) {
        int[] nums = {1,2,2,3,4};  
        int n=nums.length;
        Arrays.sort(nums);
        int count=1;
        int res;
        for(int i=n-1;i>0;i--)
        {
            if(nums[i]!=nums[i-1])
            {
                count++;
            }
            if(count==3)
            {
                System.out.println(nums[i-1]);
                break;
            }
        }
        System.out.println(nums[n-1]);
    }

}
