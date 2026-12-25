import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

// Dashboard with summary cards
public class HomePanel extends JPanel {
    HomePanel() {
        super(new GridLayout(0, 2, 16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        refresh();
    }

    void refresh() {
        removeAll();
        String today = LocalDate.now().toString();
        var appointments = Store.<Appointment>load(Store.APPOINTMENTS);
        card("Total Patients", Store.load(Store.PATIENTS).size(), new Color(14, 124, 157));
        card("Departments", Store.load(Store.DEPARTMENTS).size(), new Color(173, 58, 120));
        card("Total Doctors", Store.load(Store.DOCTORS).size(), new Color(108, 79, 182));
        card("Total Appointments", appointments.size(), new Color(46, 140, 87));
        card("Today's Appointments", appointments.stream()
                .filter(a -> a.date.toString().equals(today)
                        && a.status != AppointmentStatus.CANCELLED).count(), new Color(198, 100, 0));
        card("Unpaid Bills", Store.<Bill>load(Store.BILLS).stream()
                .filter(b -> b.status != PaymentStatus.PAID).count(), new Color(62, 76, 130));
        revalidate();
        repaint();
    }

    private void card(String title, long value, Color color) {
        JLabel label = new JLabel("<html><center><font size='7'>" + value + "</font><br>" + title
                + "</center></html>", SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(color);
        label.setForeground(Color.WHITE);
        add(label);
    }
}
