public class Palindrome {

    public static boolean checkPalindrome(int i, String s){
        int n = s.length();
        if(i>=n) return true;
        if(s.charAt(i) != s.charAt(n-i-1)){
            return false;
        }
        return checkPalindrome(i+1, s);
    }
    public static void main(String[] args) {
        String s = "madae";
        System.out.println(checkPalindrome(0, s));

    }
}
