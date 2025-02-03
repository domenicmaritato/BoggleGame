import java.util.HashSet;
import java.util.Set;

public class BoggleGame implements BoggleGameInterface {

    private static final int[] ROW_DIRECTIONS = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] COL_DIRECTIONS = {-1, 0, 1, -1, 1, -1, 0, 1};

    @Override
    public int countWords(char[][] board, DictInterface dictionary) {
        int size = board.length;
        Set<String> foundWords = new HashSet<>();
        boolean[][] visited = new boolean[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != '#') { // Skip blocked cells
                    searchWords(board, dictionary, i, j, "", visited, foundWords);
                }
            }
        }
        return foundWords.size();
    }

    @Override
    public int countWordsOfCertainLength(char[][] board, DictInterface dictionary, int wordLength) {
        int size = board.length;
        Set<String> foundWords = new HashSet<>();
        boolean[][] visited = new boolean[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != '#') { // Skip blocked cells
                    searchWordsWithLength(board, dictionary, i, j, "", visited, foundWords, wordLength);
                }
            }
        }
        return foundWords.size();
    }

    @Override
    public String anyWord(char[][] board, DictInterface dictionary) {
        int size = board.length;
        boolean[][] visited = new boolean[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != '#') {
                    String word = searchAnyWord(board, dictionary, i, j, "", visited);
                    if (!word.isEmpty()) {
                        return word;
                    }
                }
            }
        }
        return "";
    }

    private void searchWords(char[][] board, DictInterface dictionary, int row, int col, String prefix, boolean[][] visited, Set<String> foundWords) {
        int size = board.length;
        
        if (row < 0 || row >= size || col < 0 || col >= size || visited[row][col] || board[row][col] == '#') {
            return;
        }
        
        visited[row][col] = true;
        
        char letter = board[row][col];
        String word = prefix + letter;
        
        if (dictionary.searchPrefix(new StringBuilder(word)) == 2) {
            foundWords.add(word);
        }
        
        for (int i = 0; i < 8; i++) {
            searchWords(board, dictionary, row + ROW_DIRECTIONS[i], col + COL_DIRECTIONS[i], word, visited, foundWords);
        }
        
        visited[row][col] = false;
    }

    private void searchWordsWithLength(char[][] board, DictInterface dictionary, int row, int col, String prefix, boolean[][] visited, Set<String> foundWords, int wordLength) {
        int size = board.length;
        
        if (row < 0 || row >= size || col < 0 || col >= size || visited[row][col] || board[row][col] == '#' || prefix.length() > wordLength) {
            return;
        }
        
        visited[row][col] = true;
        
        char letter = board[row][col];
        String word = prefix + letter;
        
        if (word.length() == wordLength && dictionary.searchPrefix(new StringBuilder(word)) == 2) {
            foundWords.add(word);
        }
        
        for (int i = 0; i < 8; i++) {
            searchWordsWithLength(board, dictionary, row + ROW_DIRECTIONS[i], col + COL_DIRECTIONS[i], word, visited, foundWords, wordLength);
        }
        
        visited[row][col] = false;
    }

    private String searchAnyWord(char[][] board, DictInterface dictionary, int row, int col, String prefix, boolean[][] visited) {
        int size = board.length;
        
        if (row < 0 || row >= size || col < 0 || col >= size || visited[row][col] || board[row][col] == '#') {
            return "";
        }
        
        visited[row][col] = true;
        
        char letter = board[row][col];
        String word = prefix + letter;
        
        if (dictionary.searchPrefix(new StringBuilder(word)) == 2) {
            return word;
        }
        
        for (int i = 0; i < 8; i++) {
            String foundWord = searchAnyWord(board, dictionary, row + ROW_DIRECTIONS[i], col + COL_DIRECTIONS[i], word, visited);
            if (!foundWord.isEmpty()) {
                return foundWord;
            }
        }
        
        visited[row][col] = false;
        return "";
    }
}
