import java.util.Arrays;

class Lexicography{
    public static void main(String[] args){
        String arr[]  = {"John","Harry","Emlie","Ronny","Julie","Mary" };  
        Arrays.sort(arr,String.CASE_INSENSITIVE_ORDER);  
        System.out.println(Arrays.toString(arr));
    }
}