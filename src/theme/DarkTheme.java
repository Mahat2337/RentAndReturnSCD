package theme;

import javax.swing.*;
import javax.swing.plaf.ColorUIResource;
import java.awt.*;

public class DarkTheme {

    public static void applyDarkTheme() {

        UIManager.put("control", new ColorUIResource(45, 45, 45));
        UIManager.put("info", new ColorUIResource(60, 60, 60));
        UIManager.put("nimbusBase", new ColorUIResource(18, 30, 49));
        UIManager.put("nimbusAlertYellow", new ColorUIResource(248, 187, 0));
        UIManager.put("nimbusDisabledText", new ColorUIResource(128, 128, 128));
        UIManager.put("nimbusFocus", new ColorUIResource(115, 164, 209));
        UIManager.put("nimbusGreen", new ColorUIResource(176, 179, 50));
        UIManager.put("nimbusInfoBlue", new ColorUIResource(66, 139, 221));
        UIManager.put("nimbusLightBackground", new ColorUIResource(30, 30, 30));
        UIManager.put("nimbusOrange", new ColorUIResource(191, 98, 4));
        UIManager.put("nimbusRed", new ColorUIResource(169, 46, 34));
        UIManager.put("nimbusSelectedText", new ColorUIResource(255, 255, 255));
        UIManager.put("nimbusSelectionBackground", new ColorUIResource(70, 70, 70));
        UIManager.put("text", new ColorUIResource(230, 230, 230));

        UIManager.put("controlText", Color.WHITE);
        UIManager.put("menuText", Color.WHITE);
        UIManager.put("textForeground", Color.WHITE);
        UIManager.put("textBackground", new ColorUIResource(50, 50, 50));
        UIManager.put("List.background", new ColorUIResource(45, 45, 45));
        UIManager.put("List.foreground", Color.WHITE);

        try {
            for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
            }
        } catch (Exception e) {
            System.out.println("Theme Error: " + e.getMessage());
        }
    }
}
