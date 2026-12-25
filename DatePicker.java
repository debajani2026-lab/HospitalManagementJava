import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;

// A text box with a button that opens a calendar
public class DatePicker extends JPanel {
    private final JTextField text = new JTextField();
    private Date value;

    DatePicker() {
        super(new BorderLayout(4, 0));
        text.setEditable(false);
        JButton pick = new JButton("Pick date");
        pick.addActionListener(e -> openCalendar());
        add(text);
        add(pick, BorderLayout.EAST);
    }

    Date get() { return value; }

    void set(Date date) {
        value = date;
        text.setText(date == null ? "" : date.toString());
    }

    private void openCalendar() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Select Date",
                Dialog.ModalityType.APPLICATION_MODAL);
        LocalDate start = value == null ? LocalDate.now() : value.toLocalDate();
        JSpinner year = new JSpinner(new SpinnerNumberModel(start.getYear(), 1900, 2100, 1));
        year.setEditor(new JSpinner.NumberEditor(year, "#"));
        JComboBox<java.time.Month> month = new JComboBox<>(java.time.Month.values());
        month.setSelectedIndex(start.getMonthValue() - 1);
        JPanel days = new JPanel(new GridLayout(0, 7));

        Runnable draw = () -> {
            days.removeAll();
            for (String n : new String[]{"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"})
                days.add(new JLabel(n, SwingConstants.CENTER));
            YearMonth ym = YearMonth.of((int) year.getValue(), month.getSelectedIndex() + 1);
            int blanks = ym.atDay(1).getDayOfWeek().getValue() % 7;
            for (int i = 0; i < blanks; i++) days.add(new JLabel());
            for (int d = 1; d <= ym.lengthOfMonth(); d++) {
                LocalDate chosen = ym.atDay(d);
                JButton b = new JButton(String.valueOf(d));
                b.setMargin(new Insets(2, 2, 2, 2));
                b.addActionListener(e -> {
                    set(Date.from(chosen));
                    dialog.dispose();
                });
                days.add(b);
            }
            days.revalidate();
            days.repaint();
        };
        year.addChangeListener(e -> draw.run());
        month.addActionListener(e -> draw.run());
        draw.run();

        JPanel top = new JPanel();
        top.add(month);
        top.add(year);
        dialog.add(top, BorderLayout.NORTH);
        dialog.add(days);
        dialog.setSize(340, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
