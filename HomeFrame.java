import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class HomeFrame extends JFrame {
    // Definisi warna sesuai gambar yang Anda berikan
    public static final Color BG_SLATE_BLUE = new Color(108, 133, 153);
    public static final Color BTN_MUSTARD = new Color(204, 163, 29);

    public HomeFrame() {
        setTitle("Slider Puzzle");
        setSize(360, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama dengan BoxLayout
        JPanel panel = new JPanel();
        panel.setBackground(BG_SLATE_BLUE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // 1. Lem atas agar konten ke tengah
        panel.add(Box.createVerticalGlue());

        // 2. Judul dengan 2 baris menggunakan ShadowLabel kustom
        // Baris 1: SLIDER
        ShadowLabel title1 = new ShadowLabel("SLIDER", SwingConstants.CENTER);
        title1.setFont(new Font("SansSerif", Font.BOLD, 48));
        title1.setForeground(Color.WHITE);
        title1.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title1);

        // Baris 2: PUZZLE
        ShadowLabel title2 = new ShadowLabel("PUZZLE", SwingConstants.CENTER);
        title2.setFont(new Font("SansSerif", Font.BOLD, 48));
        title2.setForeground(Color.WHITE);
        title2.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title2);

        // 3. Jarak antara judul dan tombol
        panel.add(Box.createVerticalStrut(60));

        // 4. Tombol START
        JButton startBtn = new JButton("START");
        startBtn.setMaximumSize(new Dimension(145, 90));
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 25));
        startBtn.setBackground(BTN_MUSTARD);
        startBtn.setForeground(Color.WHITE);
        startBtn.setFocusPainted(false);
        startBtn.setBorderPainted(false);
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        startBtn.addActionListener(e -> {
            new LevelFrame(); // Pindah ke halaman Level
            dispose();       // Tutup halaman Home
        });

        panel.add(startBtn);

        // 5. Lem bawah
        panel.add(Box.createVerticalGlue());

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomeFrame());
    }
}

// --- Kelas Kustom untuk Efek Bayangan Teks ---
class ShadowLabel extends JLabel {
    public ShadowLabel(String text, int horizontalAlignment) {
        super(text, horizontalAlignment);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        FontMetrics fm = g2d.getFontMetrics(getFont());
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();

        // Gambar Bayangan (geser 3px)
        g2d.setFont(getFont());
        g2d.setColor(new Color(0, 0, 0, 50));
        g2d.drawString(getText(), x + 3, y + 3);

        // Gambar Teks Utama
        g2d.setColor(getForeground());
        g2d.drawString(getText(), x, y);

        g2d.dispose();
    }
}