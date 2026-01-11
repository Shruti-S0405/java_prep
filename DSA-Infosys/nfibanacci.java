import java.util.*;
import java.io.*;
public class nfibanacci {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[] arr= {1,2,3};
        int s = sc.nextInt();
        System.out.println(checkIf(arr, s));
    }
    public static boolean checkIf(int[] arr, int s){
        int cur_sum = 0, left=0;
        for(int right=0; right<arr.length; right++){
            cur_sum+=arr[right];
            while(cur_sum>s && left<=right){
                cur_sum-=arr[left];
                left++;
            }
            if(cur_sum==s)return true;
        }
        return false;
    }
}
