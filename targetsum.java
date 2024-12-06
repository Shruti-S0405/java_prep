import java.util.*;

class targetsum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        List<Integer> arr = new ArrayList<Integer>();
        for(int i=0; i<len; i++){
            arr.add(sc.nextInt());
        }
        
        int target = sc.nextInt();
        
        // for(int j=0; j<arr.size()-1; j++){
        //     for(int k=j+1; k<arr.size(); k++){
        //         if(arr)
        //     }
        // }
        HashSet<Integer> res = new HashSet<>();
        for(int j : arr){
            int diff = target - j;
            int index = arr.indexOf(j);
            arr.remove(index);
            if(arr.contains(diff)){
                // System.out.println(diff);
                // System.out.println(j);
                res.add(diff);
                res.add(j);
                System.out.println(res);
                break;
            }
            else{
                arr.add(j);
            }
        }
        /* Enter your codarr.ade here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}