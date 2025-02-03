public interface BoggleGameInterface {
    /**
     * Returns the total number of unique words of length three or more found in the 
     * board following the rules of the Boggle Game.
     * The board may include wildcards ('*') and blocked cells ('#').
     *
     * @param boggleBoard the 2-d character array representing the Boggle board
     * @param dictionary the DictInterface dictionary
     * @return total number of unique words found in the board
     */
    int countWords(char[][] boggleBoard, DictInterface dictionary);

    /**
     * Returns the total number of unique words of a given length found in the board,
     * following the rules of the Boggle Game, including support for wildcards ('*')
     * and blocked cells ('#').
     *
     * @param boggleBoard the 2-d character array representing the Boggle board
     * @param dictionary the DictInterface dictionary
     * @param wordLength the length of words to be counted
     * @return total number of unique words of the specified length found in the board
     */
    int countWordsOfCertainLength(char[][] boggleBoard, DictInterface dictionary, int wordLength);

    /**
     * Finds and returns a valid word of length three or more from the Boggle board,
     * considering the rules for wildcards ('*') and blocked cells ('#').
     *
     * @param boggleBoard the 2-d character array representing the Boggle board
     * @param dictionary the DictInterface dictionary
     * @return a valid word if one exists, otherwise an empty string
     */
    String anyWord(char[][] boggleBoard, DictInterface dictionary);
}