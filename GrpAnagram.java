import java.util.*;

public class GrpAnagram {
    public static void main(String args[]) {
        HashMap<String, List<String>> map = new HashMap<>();
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        for(String i: strs){
            char[] charArr = i.toCharArray();
            Arrays.sort(charArr);
            String str = new String(charArr);
            if(!map.containsKey(str)){
                map.put(str, new ArrayList<>());
            }
            map.get(str).add(i);
        }
        // return new ArrayList<>(map.KeySet());
        System.out.print(new ArrayList<>(map.values()));
    }
}



