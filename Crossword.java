public final class Crossword implements WordPuzzleInterface {
  private char theBoard[][];
  private int boardSize;
  private StringBuilder rowStr[];
  private StringBuilder colStr[];
  private int lastMinusCol[];
  private int lastMinusRow[];
  private DictInterface D;


	public Crossword(){
	}
  
	/*
     * fills out a word puzzle defined by an empty board. 
     * The characters in the empty board can be:
     *    '+': any letter can go here
     *    '-': no letter is allowed to go here
     *     a letter: this letter has to remain in the filled puzzle
     *  @param board is a 2-d array representing the empty board to be filled
     *  @param dictionary is the dictinary to be used for filling out the puzzle
     *  @return a 2-d array representing the filled out puzzle
     */
    public char[][] fillPuzzle(char[][] board, DictInterface dictionary){
		char[][] result = null;
		theBoard = board;
		boardSize = board[0].length;
		rowStr = new StringBuilder[boardSize];
        colStr = new StringBuilder[boardSize];
        lastMinusCol = new int[boardSize];
        lastMinusRow = new int[boardSize];
    
        for(int i=0; i<boardSize; i++){
            rowStr[i] = new StringBuilder();
            colStr[i] = new StringBuilder();
            lastMinusCol[i] = -1;
            lastMinusRow[i] = -1;
        }

		D = dictionary;
		if(solve(0, 0, 0)){
			result = new char[boardSize][boardSize];
			for(int i=0; i< boardSize; i++){
				for(int j=0; j<boardSize; j++){
					result[i][j] = rowStr[i].charAt(j);
				}
			}
		} 
		return result;
	}

    /*
     * checks if filledBoard is a correct fill for emptyBoard
     * @param emptyBoard is a 2-d array representing an empty board
     * @param filledBoard is a 2-d array representing a filled out board
     * @param dictionary is the dictinary to be used for checking the puzzle
     * @return true if rules defined in fillPuzzle has been followed and 
     *  that every row and column is a valid word in the dictionary. If a row
     *  a column has one or more '-' in it, then each segment separated by 
     * the '-' should be a valid word in the dictionary 
     */
    public boolean checkPuzzle(char[][] emptyBoard, char[][] filledBoard, DictInterface dictionary){
		int boardSize = emptyBoard[0].length;
		for(int i=0; i<boardSize; i++){
			for(int j=0; j<boardSize; j++){
				if(emptyBoard[i][j] == '+' && !Character.isLetter(filledBoard[i][j])){
					return false;
				}		
				if(emptyBoard[i][j] == '-' && filledBoard[i][j] != '-'){
					return false;
				}	
				if(Character.isLetter(emptyBoard[i][j]) && (filledBoard[i][j] != emptyBoard[i][j])){
					return false;
				}			
			}
		}

		for(int i=0; i<boardSize; i++){
			StringBuilder row = new StringBuilder();
			for(int j=0; j<boardSize; j++){
				row.append(filledBoard[i][j]);
			}
			for (String s : row.toString().split("-")){
				int res = dictionary.searchPrefix(new StringBuilder(s));
				if(res != 2 && res != 3){
					return false;
				}
			}
		}
		return true;
	}


	private boolean solve(int row, int col, /*for debugging*/ int depth){
		//for debugging
		// for(int i=0; i<depth; i++){
		// 	System.out.print(" ");
		// }
		// System.out.println(row + ", " + col + rowStr[row]);
		boolean found = false;
		switch(theBoard[row][col]){
			case '+':
				for(char c = 'a'; c<='z' && !found; c++){
					if(isValid(row, col, c)){
						rowStr[row].append(c);
						colStr[col].append(c);

						if(row == boardSize-1 && col == boardSize-1){
							return true;
						} else {
							if(col == boardSize-1){
								found = solve(row+1, 0, depth+1);
							} else {
								found = solve(row, col+1, depth+1);
							}
						}

						if(found) break;

						rowStr[row].deleteCharAt(rowStr[row].length()-1);
						colStr[col].deleteCharAt(colStr[col].length()-1);
					}
				}
				break;
			case '-':
				rowStr[row].append('-');
				colStr[col].append('-');
				int lmc = lastMinusCol[col];
				int lmr = lastMinusRow[row];
				lastMinusCol[col] = row;
				lastMinusRow[row] = col;

				if(row == boardSize-1 && col == boardSize-1){
					return true;
				} else {
					if(col == boardSize-1){
						found = solve(row+1, 0, depth+1);
					} else {
						found = solve(row, col+1, depth+1);
					}
				}

				if(found) break;

				rowStr[row].deleteCharAt(rowStr[row].length()-1);
				colStr[col].deleteCharAt(colStr[col].length()-1);
				lastMinusCol[col] = lmc;
				lastMinusRow[row] = lmr;

				break;
			default:
				if(isValid(row, col, theBoard[row][col])){
					rowStr[row].append(theBoard[row][col]);
					colStr[col].append(theBoard[row][col]);

					if(row == boardSize-1 && col == boardSize-1){
						return true;
					} else {
						if(col == boardSize-1){
							found = solve(row+1, 0, depth+1);
						} else {
							found = solve(row, col+1, depth+1);
						}
					}

					if(found) break;

					rowStr[row].deleteCharAt(rowStr[row].length()-1);
					colStr[col].deleteCharAt(colStr[col].length()-1);
			}
		}
		return found;
	}

	//is the letter already used (upper case) or are we at an edge of the board?
	private boolean isValid(int row, int col, char c){
		rowStr[row].append(c);
		colStr[col].append(c);
		int rowResult = D.searchPrefix(rowStr[row], lastMinusRow[row]+1, rowStr[row].length()-1);
		int colResult = D.searchPrefix(colStr[col], lastMinusCol[col]+1, colStr[col].length()-1);
		rowStr[row].deleteCharAt(rowStr[row].length()-1);
		colStr[col].deleteCharAt(colStr[col].length()-1);

		if(col < boardSize-1 && theBoard[row][col+1] != '-'){
			if(rowResult == 0 || rowResult == 2){
				return false;
			}
		} else {
			if(rowResult == 0 || rowResult == 1){
				return false;
			}
		}

		if(row < boardSize-1 && theBoard[row+1][col] != '-'){
			if(colResult == 0 || colResult == 2){
				return false;
			}
		} else {
			if(colResult == 0 || colResult == 1){
				return false;
			}
		}

		return true;
	}

}
