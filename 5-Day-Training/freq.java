import java.io.*;
import java.util.*;
public class Freq{
    public static void main(String args[]){
        int[] arr = {2,3,3,2};
        int min = Integer.MAX_VALUE;
        int val = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i: arr){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        for(var i: map.entrySet()){
            if(map.getValue())
        }
        System.out.println(map);
        System.out.println("The min Frequency is: "+ min + "\n"+"The Value is: "+ val);
    }
}