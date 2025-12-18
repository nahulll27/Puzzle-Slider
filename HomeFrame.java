import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    public HomeFrame() {
        setTitle("Slider Puzzle");
        setSize(360, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(UIStyle.BG_BLUE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("SLIDER PUZZLE");
        title.setFont(UIStyle.titleFont());
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);
        panel.add(Box.createVerticalStrut(60));

        panel.add(createButton("Sulit", UIStyle.BTN_YELLOW));
        panel.add(Box.createVerticalStrut(20));
        panel.add(createButton("Mudah", UIStyle.BTN_GREEN));
        panel.add(Box.createVerticalStrut(20));
        panel.add(createButton("More Games", UIStyle.BTN_LIGHT));

        add(panel);
        setVisible(true);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(220, 55));
        btn.setFont(UIStyle.buttonFont());
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.addActionListener(e -> {
            new GameFrame();
            dispose();
        });

        return btn;
    }
}
