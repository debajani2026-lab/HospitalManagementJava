import javax.swing.*;
import java.awt.*;

// Admin login shown before the main window
public class Login {
    static boolean show() {
        Font font = new Font("SansSerif", Font.PLAIN, 18);
        JTextField user = new JTextField(20);
        JPasswordField pass = new JPasswordField(20);
        user.setFont(font);
        pass.setFont(font);

        JLabel heading = new JLabel("Hospital Management System", SwingConstants.CENTER);
        heading.setFont(font.deriveFont(Font.BOLD, 24f));
        heading.setOpaque(true);
        heading.setBackground(new Color(14, 124, 157));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.add(heading);
        for (Object item : new Object[]{"Username", user, "Password", pass}) {
            if (item instanceof String) {
                JLabel label = new JLabel((String) item);
                label.setFont(font);
                panel.add(label);
            } else {
                panel.add((Component) item);
            }
        }

        while (true) {
            JOptionPane pane = new JOptionPane(panel, JOptionPane.PLAIN_MESSAGE, JOptionPane.OK_CANCEL_OPTION);
            JDialog dialog = pane.createDialog("Hospital Login");
            dialog.setSize(520, 500);
            dialog.setLocationRelativeTo(null);
            dialog.setAlwaysOnTop(true);
            dialog.setVisible(true);
            dialog.dispose();
            if (!Integer.valueOf(JOptionPane.OK_OPTION).equals(pane.getValue())) return false;
            if (user.getText().equals("admin") && new String(pass.getPassword()).equals("admin123")) return true;
            JOptionPane.showMessageDialog(null, "Wrong username or password.");
        }
    }
}
