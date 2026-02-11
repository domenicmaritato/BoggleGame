import java.util.ArrayList;
import java.util.Random;
import java.util.HashSet;

public class BoggleGame implements BoggleGameInterface {

    private char[][] board;
    private DictInterface dictionary;
    private boolean[][] used;
    private HashSet<String> words;
    private int rows;
    private int cols;

    @Override
    public char[][] generateBoggleBoard(int size) {
        if (size <= 0) {
            return null;
        }
        int stringLength = size * size;
        if (stringLength <= 0) {
            return null;
        }
        String s = generateRandomString(stringLength);
        char[][] board = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = s.charAt(i * size + j);
            }
        }
        return board;
    }

    @Override
    public int countWords(char[][] boggleBoard, DictInterface dictionary) {
        if (boggleBoard == null || dictionary == null) {
            return 0;
        }

        this.board = boggleBoard;
        this.dictionary = dictionary;

        rows = board.length;
        cols = board[0].length;

        used = new boolean[rows][cols];
        // ensure no duplicate words
        words = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                dfs(r, c, new StringBuilder());
            }
        }

        return words.size();
    }

    // check adjacent tiles
    private void dfs(int r, int c, StringBuilder current) {
        // bounds check
        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return;
        }
        // check if tile used
        if (used[r][c]) {
            return;
        }
        // add the letter
        current.append(board[r][c]);
        // 1: prefix 2: word 3: word & prefix
        int result = dictionary.searchPrefix(new StringBuilder(current.toString().toLowerCase()));
        // prune. undo & backtrack if not a prefix or word
        if (result == 0) {
            current.deleteCharAt(current.length() - 1);
            return;
        }
        // is string valid
        if (current.length() >= 3 && (result == 2 || result == 3)) {
            words.add(current.toString());
        }
        // mark current tile as used
        used[r][c] = true;
        // explore neighbors
        for (int br = -1; br <= 1; br++) {
            for (int bc = -1; bc <= 1; bc++) {
                // skip current tile
                if (br == 0 && bc == 0) {
                    continue;
                }
                // recursive call
                dfs(r + br, c + bc, current);
            }
        }
        // unlock for next neighbors
        used[r][c] = false;
        // reset
        current.deleteCharAt(current.length() - 1);
    }

    @Override
    public int countWordsOfCertainLength(char[][] boggleBoard, DictInterface dictionary, int wordLength) {
        if (boggleBoard == null || dictionary == null || wordLength <= 0) {
            return 0;
        }

        this.board = boggleBoard;
        this.dictionary = dictionary;

        rows = board.length;
        cols = board[0].length;

        used = new boolean[rows][cols];
        words = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                dfsLength(r, c, new StringBuilder(), wordLength);
            }
        }
        return words.size();
    }

    // handle dfs for length checks
    private void dfsLength(int r, int c, StringBuilder current, int wordLength) {
        // bounds check
        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return;
        }
        // check if tile used
        if (used[r][c]) {
            return;
        }
        // add the letter
        current.append(board[r][c]);
        // 1: prefix 2: word 3: word & prefix
        int result = dictionary.searchPrefix(new StringBuilder(current.toString().toLowerCase()));
        // prune. undo & backtrack if not a prefix or word
        if (result == 0) {
            current.deleteCharAt(current.length() - 1);
            return;
        }
        // check if wordlength matches
        if (current.length() == wordLength && (result == 2 || result == 3)) {
            words.add(current.toString());
        }
        // stop exploring paths
        if (current.length() < wordLength) {
            // lock tile
            used[r][c] = true;
            // explore neighbors
            for (int br = -1; br <= 1; br++) {
                for (int bc = -1; bc <= 1; bc++) {
                    if (br == 0 && bc == 0) { // skip current tile
                        continue;
                    }
                    dfsLength(r + br, c + bc, current, wordLength);
                }
            }
            // done exploring paths so unlock
            used[r][c] = false;
        }
        // resets word
        current.deleteCharAt(current.length() - 1);
    }

    @Override
    public boolean isWordInDictionary(DictInterface dictionary, String word) {
        if (word == null) {
            return false;
        }
        int result = dictionary.searchPrefix(new StringBuilder(word));
        return result == 2 || result == 3;
    }

    @Override
    public boolean isWordInBoard(char[][] boggleBoard, String word) {
        if (boggleBoard == null || word == null) {
            return false;
        }

        this.board = boggleBoard;

        rows = board.length;
        cols = board[0].length;

        // try to find a starting point
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                used = new boolean[rows][cols];
                // start searching
                if (dfsMatch(r, c, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    // dfs for isWordInBoard
    private boolean dfsMatch(int r, int c, String word, int index) {

        // bounds check
        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return false;
        }

        // tile already used
        if (used[r][c]) {
            return false;
        }

        // letter mismatch
        if (Character.toLowerCase(board[r][c]) != word.charAt(index)) {
            return false;
        }

        // full word matched
        if (index == word.length() - 1) {
            return true;
        }

        // mark tile as used
        used[r][c] = true;

        // explore all 8 neighboring tiles
        for (int br = -1; br <= 1; br++) {
            for (int bc = -1; bc <= 1; bc++) {

                // skip the current tile
                if (br == 0 && bc == 0) {
                    continue;
                }

                // recursive search on neighbor
                if (dfsMatch(r + br, c + bc, word, index + 1)) {
                    used[r][c] = false;
                    return true;
                }
            }
        }

        // backtrack (unmark tile)
        used[r][c] = false;

        return false;
    }

    @Override
    public String anyWord(char[][] boggleBoard, DictInterface dictionary) {
        if (boggleBoard == null || dictionary == null) {
            return null;
        }

        this.board = boggleBoard;
        this.dictionary = dictionary;

        rows = board.length;
        cols = board[0].length;

        used = new boolean[rows][cols];

        // try every tile as a starting point
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                String found = dfsAny(r, c, new StringBuilder());

                // stop when a word is found
                if (found != null) {
                    return found;
                }
            }
        }

        return null; // no word exists
    }

    private String dfsAny(int r, int c, StringBuilder current) {

        // bounds check
        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return null;
        }

        // tile already used
        if (used[r][c]) {
            return null;
        }

        // add letter
        current.append(board[r][c]);

        int result = dictionary.searchPrefix(
                new StringBuilder(current.toString().toLowerCase()));

        // prune if not prefix/word
        if (result == 0) {
            current.deleteCharAt(current.length() - 1);
            return null;
        }

        // return word
        if (current.length() >= 3 &&
                (result == 2 || result == 3)) {

            return current.toString();
        }

        used[r][c] = true;

        // explore neighbors
        for (int br = -1; br <= 1; br++) {
            for (int bc = -1; bc <= 1; bc++) {

                if (br == 0 && bc == 0)
                    continue;

                String found = dfsAny(r + br, c + bc, current);

                // if neighbor found word, return
                if (found != null) {
                    used[r][c] = false;
                    return found;
                }
            }
        }

        used[r][c] = false;

        // backtrack
        current.deleteCharAt(current.length() - 1);

        return null;
    }

    @Override
    public ArrayList<Tile> markWordInBoard(char[][] boggleBoard, String word) {

        if (boggleBoard == null || word == null) {
            return null;
        }

        this.board = boggleBoard;

        rows = board.length;
        cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                used = new boolean[rows][cols];

                ArrayList<Tile> result = dfsMark(r, c, word, 0);

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    // dfs for markwordinboard
    private ArrayList<Tile> dfsMark(int r, int c,
            String word,
            int index) {

        // bounds check
        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return null;
        }

        // already used
        if (used[r][c]) {
            return null;
        }

        // letter mismatch
        if (Character.toLowerCase(board[r][c]) != word.charAt(index)) {
            return null;
        }

        // create path starting at this tile
        ArrayList<Tile> path = new ArrayList<>();
        path.add(new Tile(r, c));

        // full word matched
        if (index == word.length() - 1) {
            return path;
        }

        used[r][c] = true;

        // explore neighbors
        for (int br = -1; br <= 1; br++) {
            for (int bc = -1; bc <= 1; bc++) {

                if (br == 0 && bc == 0)
                    continue;

                ArrayList<Tile> next = dfsMark(r + br, c + bc, word, index + 1);

                if (next != null) {

                    // add current tile to front
                    path.addAll(next);

                    used[r][c] = false;
                    return path;
                }
            }
        }

        used[r][c] = false;

        return null;
    }

    @Override
    public boolean checkTiles(char[][] boggleBoard, ArrayList<Tile> tiles, String word) {
        if (tiles == null || word == null) {
            return false;
        }

        if (tiles.size() != word.length()) {
            return false;
        }

        HashSet<String> visited = new HashSet<>();

        for (int i = 0; i < tiles.size(); i++) {
            Tile currentTile = tiles.get(i);

            char boardLetter = boggleBoard[currentTile.row][currentTile.col];

            char wordLetter = word.charAt(i);

            
            String key = currentTile.row + "," + currentTile.col;
            //debugging ... no reuse
            if(visited.contains(key)) {
                return false;
            }

            if (Character.toLowerCase(boardLetter) != Character.toLowerCase(wordLetter)) {
                return false;
            }

            if (i == 0) {
                continue;
            }

            Tile previousTile = tiles.get(i - 1);

            // distance between tiles
            int rowDifference = Math.abs(currentTile.row - previousTile.row);
            int colDifference = Math.abs(currentTile.col - previousTile.col);

            // tiles must be adjacent
            if (rowDifference > 1 || colDifference > 1) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String anyWord(char[][] boggleBoard, DictInterface dictionary, int length) {
        if (boggleBoard == null || dictionary == null || length <= 0) {
            return null;
        }

        this.board = boggleBoard;
        this.dictionary = dictionary;

        rows = board.length;
        cols = board[0].length;

        used = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                String found = dfsAnyLength(r, c,
                        new StringBuilder(),
                        length);

                if (found != null) {
                    return found;
                }
            }
        }

        return null;
    }

    // dfs for anyword
    private String dfsAnyLength(int r, int c, StringBuilder current, int length) {

        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return null;
        }

        if (used[r][c]) {
            return null;
        }

        current.append(board[r][c]);

        int result = dictionary.searchPrefix(new StringBuilder(current.toString().toLowerCase()));

        if (result == 0) {
            current.deleteCharAt(current.length() - 1);
            return null;
        }

        if (current.length() == length && (result == 2 || result == 3)) {
            return current.toString();
        }

        if (current.length() < length) {

            used[r][c] = true;

            for (int br = -1; br <= 1; br++) {
                for (int bc = -1; bc <= 1; bc++) {

                    if (br == 0 && bc == 0)
                        continue;

                    String found = dfsAnyLength(r + br, c + bc, current, length);

                    if (found != null) {
                        used[r][c] = false;
                        return found;
                    }
                }
            }

            used[r][c] = false;
        }

        current.deleteCharAt(current.length() - 1);

        return null;
    }

    private String generateRandomString(int length) {
        int leftLimit = 97; // letter 'a'
        int rightLimit = 122; // letter 'z'
        int targetStringLength = length;
        Random random = new Random();

        String generatedString = random.ints(leftLimit, rightLimit + 1)
                .limit(targetStringLength)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString().toUpperCase();

        // System.out.println(generatedString);
        return generatedString;
    }
}
