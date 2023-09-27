/**
 * Test Program for Assignment 1.
 * Example Usage to test fillPuzzle and checkPuzzle: java CrosswordTest dict8.txt test3a.txt
 * Example Usage to test checkPuzzle only: java CrosswordTest dict8.txt test3a.txt test3a-sol.txt
 */
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CrosswordTest {
    public static void main(String[] args) throws FileNotFoundException {
        new CrosswordTest(args);
      }
    
    public CrosswordTest(String[] args) throws FileNotFoundException {
        //check arguments
        if(args.length < 2){
            usage();
        }
        //Read the dictionary
        Scanner fileScan = new Scanner(new FileInputStream(args[0]));
        String st;
        DictInterface D = new MyDictionary();
    
        while (fileScan.hasNext())
        {
            st = fileScan.nextLine();
            D.add(st);
        }
        fileScan.close();
    
        // Parse input file of the Crossword board to create 2-d grid of characters    
        char[][] emptyBoard = readBoard(args[1]);
        char[][] filledBoard = null;
        if(args.length >= 3){
            filledBoard = readBoard(args[2]);
        }

        Crossword cr = new Crossword();
    
        if(filledBoard == null){
            char[][] solution = cr.fillPuzzle(emptyBoard, D);
            if(solution != null) {
                printSolution(solution);
                if(cr.checkPuzzle(emptyBoard, solution, D)){
                    System.out.println("Solution is correct");    
                } else {
                    System.out.println("Solution is incorrect");    
                }
            } else {
                System.out.println("No solutions found.");
            }
        } else {
            if(cr.checkPuzzle(emptyBoard, filledBoard, D)){
                System.out.println("Solution is correct");    
            } else {
                System.out.println("Solution is incorrect");    
            }
        }       
    }


    private void printSolution(char[][] board){
        int boardSize = board[0].length;
        for(int i=0; i<boardSize; i++){
            for(int j=0; j<boardSize; j++){
                System.out.print(Character.toUpperCase(board[i][j]));
            }
            System.out.println();
        }
    }

    private char[][] readBoard(String fileName) throws FileNotFoundException{
        Scanner fReader = new Scanner(new FileInputStream(fileName));
        String input = fReader.nextLine();
        int boardSize = Integer.parseInt(input);
        char[][] theBoard = new char[boardSize][boardSize];
       
        for (int i = 0; i < boardSize; i++)
        {
            String rowString = fReader.nextLine();
            for (int j = 0; j < boardSize; j++)
            {
                theBoard[i][j] = Character.toLowerCase(rowString.charAt(j));
            }
        }
        fReader.close();
        return theBoard;
    }

    private void usage(){
        System.out.println("Usage: java CrosswordTest <dictionary file name> <empty board file name> [<filled board file name>]");
        System.exit(0);
    }
}
