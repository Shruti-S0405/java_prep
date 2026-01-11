import java.util.*;
import java.io.*;

public class Pow {
    public static void main(String[] args) {
        //pow(int a, int b)
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int ans = pow(a,b);
        System.out.println(a+ " to the power "+b+ " is "+ ans);
    }

    public static int pow(int a, int b){
        int ans = 1;
        for(int i=0; i<b; i++){
            ans *= a;
        }
        return ans;
    }
}
