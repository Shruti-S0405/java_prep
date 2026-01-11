public class Backtracking{
    // Function to print n-1 using backtracking
    public static void printN(int i, int n){
        if(i>n) return;
        printN(i+1,n);
        System.out.println(i);
    }
    public static void main(String[] args) {
        int n =3;
        printN(1,n);
    }
}
