import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Ktop{
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,3};
        int k = 2;
        List<Integer>[] bucket = new List[arr.length + 1];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : arr){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        for(int key: map.keySet()){
            int freq = map.get(key);
            if(bucket[freq]==null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }
        int[] a = new int[k];
        int counter = 0;
        for(int j=bucket.length - 1 ; j>=0 && counter<k; j--){
            if(bucket[j] != null){
                final[counter++] = bucket[j];
            }
        }
        // System.out.println();

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(final));


        System.out.println(map);

    }
}