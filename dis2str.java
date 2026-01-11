import java.util.*;

public class dis2str {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        
        //len of the array
        int len = sc.nextInt();
        
        //Get the str as space sep in a str array
        String[] str = new String[len];
        
        for(int i=0; i<len; i++){
            str[i] = sc.next();
        }

        
        String start = sc.next();
        String end = sc.next();

        System.out.println(Arrays.toString(str));

        //start index and stop index

        int start_index = Arrays.asList(str).indexOf(start);
        int end_index = Arrays.asList(str).indexOf(end);

        ArrayList<String> res = new ArrayList<>();
        StringBuilder result = new StringBuilder();

        for(int i=start_index+1 ;i<end_index; i++){
            res.add(str[i]);
        }
        System.out.println(start_index);
        System.out.println(end_index);

        for(String word : res){
            result.append(word);
        }


        System.out.println(res);
        System.out.println(result);

        System.out.println(result.length());





    }
}