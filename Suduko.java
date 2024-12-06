import java.util.*;

class Suduko{
    public static void main(String[] args) {
        boolean res = true;
        char[][] board = {{'5','3','.','.','7','.','.','.','.'},
                            {'6','.','.','1','9','5','.','.','.'},
                            {'.','9','8','.','.','.','.','6','.'},
                            {'8','.','.','.','6','.','.','.','3'},
                            {'4','.','.','8','.','3','.','.','1'},
                            {'7','.','.','.','2','.','.','.','6'},
                            {'.','6','.','.','.','.','2','8','.'},
                            {'.','.','.','4','1','9','.','.','5'},
                            {'.','.','.','.','8','.','.','7','9'}};
        System.out.println(Arrays.toString(board));
        HashSet<char> row = new HashSet<>();
        HashSet<char> col = new HashSet<>();
        HashSet<char> box = new HashSet<>();
        
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i,j]=='.'){
                    if(!row.add(board[i,j])){
                        res = false;
                    }
                }

                if(board[j,i]=='.'){
                    if(!row.add(board[j,i])){
                        res = false;
                    }
                }

            }
        }
        for(int k=0; k<9; k=k+3){
            for(int l=0; l<9; l=l+3){
                if(!box.add(board[i,j])){
                    return false;
                }
            }
        }
    }
}