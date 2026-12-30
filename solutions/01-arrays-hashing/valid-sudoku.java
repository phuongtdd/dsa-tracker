import java.util.*;
class Solution {
    //Set + Composite key to achieve single pass
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet();
        //Create set to find duplicate char
        for(int row=0; row<9; row++){ //Row
            for(int col=0; col<9; col++){ //Col
                if(board[row][col] == '.'){ //Skip .
                    continue;
                }
                //Store index of char with Box, Row, Col index
                if(!seen.add("B"+ ((row/3)*3+col/3) + ":" + board[row][col]) //Box: 0 Value 5 <=> B0:5
                   || !seen.add("R"+ row + ":"+ board[row][col]) //Row: 0 Value 5 <=> R0:5
                   || !seen.add("C"+ col + ":"+ board[row][col])){ //Col: 0 Value 5 <=> C0:5
                    return false;
                }
            }
        }
        return true;
    }
}