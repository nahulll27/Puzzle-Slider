import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

public class PuzzleBoard extends JPanel {
    private int size;
    private JButton[][] buttons;
    private int emptyRow, emptyCol;

    // Warna tema untuk kotak kosong (Biru Slate)
    private final Color EMPTY_COLOR = new Color(108, 133, 153);
    private String[] correctNumbers;
    private ImageIcon[] correctIcons;

    public PuzzleBoard(int size) {
        this.size = size;
        this.buttons = new JButton[size][size];
        this.correctNumbers = new String[size * size];
        this.correctIcons = new ImageIcon[size * size];

        // --- UPDATE: Ketebalan Garis (Gap) ---
        // 1 pixel untuk mode gambar (4x4) agar menyatu
        // 2 pixel untuk angka agar terlihat tipis dan rapi
        int gap = (size == 4) ? 1 : 2;

        setLayout(new GridLayout(size, size, gap, gap));
        setBackground(new Color(40, 44, 52)); // Warna latar belakang di celah garis

        initBoard();
        shuffle();
    }

    private void initBoard() {
        BufferedImage fullImg = null;
        if (size == 4) {
            try {
                fullImg = ImageIO.read(new File("puzzle_img.jpg"));
            } catch (Exception e) {
                System.err.println("Gambar tidak ditemukan. Menggunakan mode angka.");
            }
        }

        // Font dinamis: 32 (3x3), 24 (4x4), 18 (5x5)
        int fontSize = (size == 3) ? 32 : (size == 4 ? 24 : 18);

        int count = 0;
        int num = 1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                JButton btn = new JButton();
                btn.setFocusPainted(false);
                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

                // Menghapus margin agar angka tidak terpotong (mencegah "...")
                btn.setMargin(new Insets(0, 0, 0, 0));
                btn.setFont(new Font("SansSerif", Font.BOLD, fontSize));

                if (i == size - 1 && j == size - 1) {
                    btn.setText("");
                    btn.setIcon(null);
                    btn.setBackground(EMPTY_COLOR);
                    correctNumbers[count] = "";
                    correctIcons[count] = null;
                    emptyRow = i;
                    emptyCol = j;
                } else if (size == 4 && fullImg != null) {
                    // Logika Potong Gambar
                    int w = fullImg.getWidth() / size;
                    int h = fullImg.getHeight() / size;
                    BufferedImage sub = fullImg.getSubimage(j * w, i * h, w, h);
                    ImageIcon icon = new ImageIcon(sub.getScaledInstance(90, 90, Image.SCALE_SMOOTH));

                    btn.setIcon(icon);
                    btn.setBackground(Color.WHITE);
                    correctIcons[count] = icon;
                    correctNumbers[count] = null;
                } else {
                    // Logika Angka
                    String val = String.valueOf(num++);
                    btn.setText(val);
                    btn.setBackground(Color.WHITE);
                    btn.setForeground(new Color(50, 50, 50));
                    correctNumbers[count] = val;
                    correctIcons[count] = null;
                }

                int r = i, c = j;
                btn.addActionListener(e -> move(r, c));
                buttons[i][j] = btn;
                add(btn);
                count++;
            }
        }
    }

    public void move(int r, int c) {
        // Cek apakah kotak yang diklik bertetangga dengan kotak kosong
        if (Math.abs(r - emptyRow) + Math.abs(c - emptyCol) == 1) {
            // Pindahkan Konten ke Kotak Kosong
            buttons[emptyRow][emptyCol].setText(buttons[r][c].getText());
            buttons[emptyRow][emptyCol].setIcon(buttons[r][c].getIcon());
            buttons[emptyRow][emptyCol].setBackground(Color.WHITE);

            // Kosongkan Kotak yang diklik
            buttons[r][c].setText("");
            buttons[r][c].setIcon(null);
            buttons[r][c].setBackground(EMPTY_COLOR);

            emptyRow = r;
            emptyCol = c;

            if (isSolved()) {
                JOptionPane.showMessageDialog(this, "🎉 Level " + size + "x" + size + " Selesai!");
            }
        }
    }

    public void shuffle() {
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < size * size; i++) indices.add(i);
        Collections.shuffle(indices);

        int idx = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int randomIdx = indices.get(idx++);

                // Gunakan data referensi 'correct' agar tidak ada sisa teks/angka
                if (size == 4 && correctIcons[0] != null) {
                    buttons[i][j].setIcon(correctIcons[randomIdx]);
                    buttons[i][j].setText("");
                } else {
                    buttons[i][j].setText(correctNumbers[randomIdx]);
                    buttons[i][j].setIcon(null);
                }

                // Update warna dan posisi emptyRow berdasarkan data hasil acak
                if (buttons[i][j].getText().equals("") && buttons[i][j].getIcon() == null) {
                    buttons[i][j].setBackground(EMPTY_COLOR);
                    emptyRow = i;
                    emptyCol = j;
                } else {
                    buttons[i][j].setBackground(Color.WHITE);
                }
            }
        }
    }

    private boolean isSolved() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (size == 4 && correctIcons[0] != null) {
                    if (buttons[i][j].getIcon() != correctIcons[count]) return false;
                } else {
                    if (!buttons[i][j].getText().equals(correctNumbers[count])) return false;
                }
                count++;
            }
        }
        return true;
    }
}