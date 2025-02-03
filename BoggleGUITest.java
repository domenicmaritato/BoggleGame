import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoggleGUITest {
    private JFrame frame;
    private JPanel boardPanel;
    private JTextArea outputArea;
    private JButton findWordButton;
    private BoggleGame game;
    private DictInterface dictionary;
    private char[][] board;
    
    public BoggleGUITest(BoggleGame game, DictInterface dictionary, char[][] board) {
        this.game = game;
        this.dictionary = dictionary;
        this.board = board;
        initialize();
    }
    
    private void initialize() {
        frame = new JFrame("Boggle Game Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        
        boardPanel = new JPanel(new GridLayout(board.length, board[0].length));
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                JLabel label = new JLabel(" " + board[i][j] + " ", SwingConstants.CENTER);
                label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                boardPanel.add(label);
            }
        }
        
        findWordButton = new JButton("Find a Word");
        findWordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String word = game.anyWord(board, dictionary);
                outputArea.setText(word.isEmpty() ? "No valid word found." : "Found word: " + word);
            }
        });
        
        outputArea = new JTextArea(5, 20);
        outputArea.setEditable(false);
        
        frame.setLayout(new BorderLayout());
        frame.add(boardPanel, BorderLayout.CENTER);
        frame.add(findWordButton, BorderLayout.SOUTH);
        frame.add(new JScrollPane(outputArea), BorderLayout.NORTH);
        
        frame.setVisible(true);
    }
    
    public static void main(String[] args) {
        char[][] testBoard = {
            {'T', 'R', 'A', 'P'},
            {'S', '*', 'E', 'L'},
            {'I', 'D', 'O', 'G'},
            {'#', 'N', 'E', 'T'}
        };
        
        BoggleGame game = new BoggleGame();
        DictInterface dictionary = new MyDictionary();
        new BoggleGUITest(game, dictionary, testBoard);
    }
}