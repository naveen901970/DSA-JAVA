import java.util.Scanner;

public class nQueen_Singel_solution {


    static int count=0;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        

        int n = sc.nextInt();
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'X';
            }
        }
      if(  pattern(board,0)){
        print(board);
        System.out.println("there is possible solution");
      }else{
        System.out.println("not there possible solution");
      }
        System.out.println("==========================================================");
        System.out.println("the total count of the n queen is:-"+ count);

    }

    public static boolean pattern(char[][] board, int row ) {
        if (row == board.length) {
           
             count++;
            return true;
        }

        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';
                if(pattern(board,row+1 )){
                    return true;
                }else{
                    board[row][j] = '.';
                }
                
            }
        }
        return false;

       
    }

    public static boolean isSafe(char[][] board, int row, int col) {
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public static void print(char[][] board) {
        System.out.println("=========chess board=====");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j]+" "); 
            }
            System.out.println();
        }

        
    }
}
