class ScoreString {
    public static void main(String[] args){
        scoreOfString("hello");
    }
    public static int scoreOfString(String s) {
        System.out.println(getAscii('b'));
        return 0;
    }
    public static int getAscii(char a){
        int ran = 97;
        for(char i = 'a'; i<='z'; i++){
            if(i==a){
                return ran;
            }
            ran++;
        }
        return -1;
    }
}