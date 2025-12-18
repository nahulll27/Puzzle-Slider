import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    public GameFrame() {
        setTitle("Puzzle 3x3");
        setSize(360, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        PuzzleBoard board = new PuzzleBoard();

        JButton shuffle = new JButton("Acak");
        shuffle.setFont(UIStyle.buttonFont());
        shuffle.setBackground(UIStyle.BTN_YELLOW);
        shuffle.setForeground(Color.WHITE);
        shuffle.setFocusPainted(false);
        shuffle.addActionListener(e -> board.shuffle());

        add(board, BorderLayout.CENTER);
        add(shuffle, BorderLayout.SOUTH);

        setVisible(true);
    }
}
