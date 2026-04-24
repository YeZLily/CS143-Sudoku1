import java.io.*;
import java.util.*;

public class SudokuBoard {
   private char[][] board;

   public SudokuBoard(String fileName) {
      board = new char[9][9];

      try {
         Scanner input = new Scanner(new File(fileName));

         for (int r = 0; r < board.length; r++) {
            String line = input.nextLine();
            for (int c = 0; c < board[r].length; c++) {
               board[r][c] = line.charAt(c);
            }
         }

      } catch (FileNotFoundException e) {
         System.out.println("FILE DOES NOT EXIST");
      }
   }
   
   public String toString() {
      String result = "";
   
      for (int r = 0; r < board.length; r++) {
         result += "| ";
         for (int c = 0; c < board[r].length; c++) {
            result += board[r][c] + " ";
   
            if (c == 2 || c == 5) {
               result += "| ";
            }
            }
   
         result += "|\n";
   
         if (r == 2 || r == 5) {
               result += "|-------|-------|-------|\n";
         }
      }
   
      return result;
   }
}

/*

| 2 . . | 1 . 5 | . . 3 |
| . 5 4 | . . . | 7 1 . |
| . 1 . | 2 . 3 | . 8 . |
|-------|-------|-------|
| 6 . 2 | 8 . 7 | 3 . 4 |
| . . . | . . . | . . . |
| 1 . 5 | 3 . 9 | 8 . 6 |
|-------|-------|-------|
| . 2 . | 7 . 1 | . 6 . |
| . 8 1 | . . . | 2 4 . |
| 7 . . | 4 . 2 | . . 1 |

*/
