import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class PuzzleBoard extends JPanel {

    private JButton[][] buttons = new JButton[3][3];
    private int emptyRow = 2, emptyCol = 2;

    public PuzzleBoard() {
        setLayout(new GridLayout(3, 3, 8, 8));
        setBackground(UIStyle.BG_BLUE);
        initButtons();
        shuffle();
    }

    private void initButtons() {
        int number = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 22));
                btn.setFocusPainted(false);
                btn.setBackground(Color.WHITE);

                if (i == 2 && j == 2) {
                    btn.setText("");
                } else {
                    btn.setText(String.valueOf(number++));
                }

                int r = i, c = j;
                btn.addActionListener(e -> move(r, c));

                buttons[i][j] = btn;
                add(btn);
            }
        }
    }

    public void move(int r, int c) {
        if (Math.abs(r - emptyRow) + Math.abs(c - emptyCol) == 1) {

            buttons[emptyRow][emptyCol].setText(buttons[r][c].getText());
            buttons[r][c].setText("");

            emptyRow = r;
            emptyCol = c;

            if (isSolved()) {
                JOptionPane.showMessageDialog(this, "🎉 Puzzle Selesai!");
                shuffle();
            }
        }
    }

    private boolean isSolved() {
        int expected = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (i == 2 && j == 2) {
                    return buttons[i][j].getText().equals("");
                }

                if (!buttons[i][j].getText().equals(String.valueOf(expected++))) {
                    return false;
                }
            }
        }
        return true;
    }

    public void shuffle() {
        ArrayList<String> list = new ArrayList<>();

        for (int i = 1; i <= 8; i++) list.add(String.valueOf(i));
        list.add("");

        Collections.shuffle(list);

        int idx = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText(list.get(idx));
                if (list.get(idx).equals("")) {
                    emptyRow = i;
                    emptyCol = j;
                }
                idx++;
            }
        }
    }
}
