import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private PuzzleBoard board;

    public GameFrame(int size) {
        setTitle("Puzzle " + size + "x" + size);
        setSize(360, 520); // Ukuran sedikit lebih tinggi untuk memberi ruang tombol
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        board = new PuzzleBoard(size);
        // Menggunakan GridLayout(1, 2) agar tombol Acak dan Kembali bersandingan
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottomPanel.setBackground(new Color(108, 133, 153)); // Menggunakan warna latar Home

        JButton shuffle = new JButton("Acak");
        shuffle.setFont(new Font("SansSerif", Font.BOLD, 16));
        shuffle.setBackground(new Color(204, 163, 29)); // Warna Mustard
        shuffle.setForeground(Color.WHITE);
        shuffle.setFocusPainted(false);
        shuffle.setBorderPainted(false);
        shuffle.addActionListener(e -> board.shuffle());

        // Tombol Kembali
        JButton backBtn = new JButton("Kembali");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        backBtn.setBackground(Color.DARK_GRAY);
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setBorderPainted(false);
        backBtn.addActionListener(e -> {
            new LevelFrame(); // Membuka kembali halaman utama
            dispose();       // Menutup halaman game saat ini
        });

        // 3. Masukkan kedua tombol ke dalam bottomPanel
        bottomPanel.add(shuffle);
        bottomPanel.add(backBtn);

        // 4. Masukkan komponen ke Frame Utama
        add(board, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH); // Memperbaiki kesalahan: sebelumnya Anda memasukkan 'shuffle' langsung

        setVisible(true);
    }
}