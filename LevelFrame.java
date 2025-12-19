import javax.swing.*;
import java.awt.*;

public class LevelFrame extends JFrame {

    public LevelFrame() {
        setTitle("Pilih Level");
        setSize(360, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(HomeFrame.BG_SLATE_BLUE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalGlue());

        // Judul Halaman Level
        ShadowLabel title = new ShadowLabel("PILIH LEVEL", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title);

        panel.add(Box.createVerticalStrut(40));

        // Tombol Level 3x3 (Easy)
        panel.add(createLevelButton("Pemanasan", 3));
        panel.add(Box.createVerticalStrut(15));

        // Tombol Level 4x4 (Normal)
        panel.add(createLevelButton("Tantangan", 4));
        panel.add(Box.createVerticalStrut(15));

        // Tombol Level 5x5 (Sulit)
        panel.add(createLevelButton("Uji Otak", 5));

        panel.add(Box.createVerticalStrut(40));

        // Tombol Kembali ke Home
        JButton backBtn = new JButton("KEMBALI");
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backBtn.setForeground(Color.WHITE);
        backBtn.setContentAreaFilled(false); // Agar terlihat seperti teks saja atau outline
        backBtn.setBorderPainted(false);
        backBtn.addActionListener(e -> {
            new HomeFrame();
            dispose();
        });
        panel.add(backBtn);

        panel.add(Box.createVerticalGlue());

        add(panel);
        setVisible(true);
    }

    // Helper method untuk membuat tombol level agar rapi
    private JButton createLevelButton(String text, int size) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        btn.setBackground(HomeFrame.BTN_MUSTARD);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.addActionListener(e -> {
            // Membuka GameFrame dengan mengirimkan ukuran grid
            new GameFrame(size);
            dispose();
        });
        return btn;
    }
}