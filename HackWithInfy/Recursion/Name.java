
public class Name{

    public static void printName(int i, int n){
        if(i>n) return;
        System.out.println("Shruti");
        printName(i+1, n);
    }

    public static void main(String[] args) {
        int n = 3;
        printName(1,n);
    }
}