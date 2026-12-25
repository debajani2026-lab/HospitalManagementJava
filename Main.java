import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            if (!Login.show()) return;
            JFrame frame = new JFrame("Hospital Management System");
            CardLayout cards = new CardLayout();
            JPanel content = new JPanel(cards);
            JMenu menu = new JMenu("Forms");
            HomePanel home = new HomePanel();
            content.add(home, "Home");
            JMenuItem homeItem = new JMenuItem("Home");
            homeItem.addActionListener(e -> {
                home.refresh();
                cards.show(content, "Home");
            });
            menu.add(homeItem);
            BaseForm<?>[] forms = {new PatientForm(), new DepartmentForm(), new DoctorForm(), new AppointmentForm(),
                    new PrescriptionForm(), new BillForm()};
            for (BaseForm<?> form : forms) {
                content.add(form, form.title);
                JMenuItem item = new JMenuItem(form.title);
                item.addActionListener(e -> {
                    form.onShow();
                    cards.show(content, form.title);
                });
                menu.add(item);
            }
            JMenuItem exit = new JMenuItem("Exit");
            exit.addActionListener(e -> System.exit(0));
            menu.addSeparator();
            menu.add(exit);
            JMenuBar bar = new JMenuBar();
            bar.add(menu);
            frame.setJMenuBar(bar);
            frame.add(content);
            frame.setSize(850, 600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
