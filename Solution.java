import java.io.*;
import java.util.*;
import java.util.Map;
import java.lang.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        HashMap<Integer, Integer> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        for(int i=0; i<len; i++){
            int ele = sc.nextInt();
            map.put(ele,Math.min(map.getOrDefault(ele,0)+1,2));
        }
        // System.out.println(map);
        for(Map.Entry<Integer, Integer> res : map.entrySet()){
            int key = res.getKey();
            int value = res.getValue();
            for(int j = 0; j<value; j++){
                System.out.print(key+" ");
            }
        }
        
    }
}