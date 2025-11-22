public class sudoku_problrm{
    public static boolean sudoku_solution(int sudoku[][],int row,int col) {
        //base case
       if(row==9){
        return true;
       }
            
        int nextrow=row ;int nextcol=col+1;
        if(col+1==9){
            nextrow=row+1;
            nextcol=0;

        }
   
        //if  there already exists a number the 
        if(sudoku[row][col] != 0){
            return sudoku_solution(sudoku,nextrow,nextcol);
        }

        //recursion
        for(int digit=1;digit<=9;digit++){
            if(isSafe(sudoku,row,col,digit)){
                sudoku[row][col]=digit;
                if(sudoku_solution(sudoku, nextrow, nextcol)){
                    return true;

                }
                sudoku[row][col]=0;
            }
           
        }
        return false;
    }


    public static boolean isSafe(int sudoku[][], int row, int col, int digit) {
        // row check
        for(int i = 0; i < 9; i++) {
            if(sudoku[row][i] == digit) {
                return false;
            }
        }
    
        // column check
        for(int i = 0; i < 9; i++) {
            if(sudoku[i][col] == digit) {
                return false;
            }
        }
    
        // 3x3 grid check
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for(int i = startRow; i < startRow + 3; i++) {
            for(int j = startCol; j < startCol + 3; j++) {
                if(sudoku[i][j] == digit) {
                    return false;
                }
            }
        }
    
        return true;
    }
    



    public static void printer(int sudoku[][]) {
        for(int i=0;i<sudoku.length;i++){
            for(int j=0;j<sudoku.length;j++){
                System.out.print(sudoku[i][j]+" ");
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        

        int sudoku[][] = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
        

            if(sudoku_solution(sudoku,0,0)){
                System.out.println("it has possible solution");
                System.out.println("====================================================================");
                printer(sudoku);


            }else{
                System.out.println("it has  no solution");
            }

    }
}
