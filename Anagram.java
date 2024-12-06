import java.util.*;

class Anagram {
    public static void main(String args[]) {
        HashMap<String, Integer> map = new HashMap<>();
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        for(String i: strs){
            char[] charArr = i.toCharArray();
            Arrays.sort(charArr);
            System.out.println(charArr);
            String str = new String(charArr);
            map.put(str, map.getOrDefault(str,0)+1);
        }
        // return new ArrayList<>(map.KeySet());
        System.out.println(map);
    }
}

