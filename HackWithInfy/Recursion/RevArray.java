
import java.util.Arrays;



public class RevArray {

    //Reverse an array using recursion
    public static void rev(int i, int[] arr, int n){
        if(i>=n/2) return;
        int temp = arr[i];
        arr[i] = arr[n-i-1];
        arr[n-i-1] = temp;
        rev(i+1, arr, n);
    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,3,1};
        rev(0,arr,arr.length);

        System.out.println(Arrays.toString(arr));
    }
}
