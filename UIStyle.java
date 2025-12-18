import java.awt.*;

public class UIStyle {

    public static final Color BG_BLUE = new Color(119, 146, 168, 255);
    public static final Color BTN_YELLOW = new Color(201, 162, 23);
    public static final Color BTN_GREEN = new Color(4, 30, 14);
    public static final Color BTN_LIGHT = new Color(3, 15, 23);

    public static Font titleFont() {
        return new Font("Arial Rounded MT Bold", Font.BOLD, 36);
    }

    public static Font buttonFont() {
        return new Font("Arial", Font.BOLD, 18);
    }
}
