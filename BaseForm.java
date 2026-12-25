import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.util.regex.Pattern;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

// Common layout and Add/Update/Delete logic shared by all three forms
public abstract class BaseForm<T> extends JPanel {
    final String title;
    private final String file;
    protected ArrayList<T> list;
    private final JPanel fields = new JPanel(new GridLayout(0, 2, 8, 6));
    private final DefaultTableModel model;
    private final JTable table;

    private final Color color, light;
    private final JPanel buttons;

    BaseForm(String title, String file, String... columns) {
        super(new BorderLayout(10, 10));
        this.title = title;
        this.file = file;
        list = Store.load(file);
        int[][] theme = switch (title) {
            case "Patient" -> new int[][]{{14, 124, 157}, {230, 244, 250}};
            case "Doctor" -> new int[][]{{108, 79, 182}, {241, 236, 252}};
            case "Department" -> new int[][]{{173, 58, 120}, {251, 234, 243}};
            case "Prescription" -> new int[][]{{0, 121, 107}, {228, 244, 242}};
            case "Billing" -> new int[][]{{62, 76, 130}, {234, 236, 248}};
            default -> new int[][]{{46, 140, 87}, {232, 246, 237}};
        };
        color = new Color(theme[0][0], theme[0][1], theme[0][2]);
        light = new Color(theme[1][0], theme[1][1], theme[1][2]);
        setBackground(light);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            int i = table.getSelectedRow();
            if (i >= 0 && !e.getValueIsAdjusting()) fill(selected());
        });

        JPanel buttons = new JPanel();
        button(buttons, "Add", new Color(46, 125, 50), this::add);
        button(buttons, "Update", new Color(198, 100, 0), this::update);
        button(buttons, "Delete", new Color(198, 40, 40), this::delete);
        button(buttons, "Clear", new Color(84, 110, 122), this::reset);

        JLabel heading = new JLabel(title + " Management");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 20f));
        heading.setOpaque(true);
        heading.setBackground(color);
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        table.setRowHeight(24);
        table.setSelectionBackground(color);
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setBackground(color);
        table.getTableHeader().setForeground(Color.WHITE);

        fields.setOpaque(false);
        buttons.setOpaque(false);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        JTextField search = new JTextField(20);
        search.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                table.clearSelection();
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(search.getText())));
            }
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
        buttons.add(new JLabel("Search:"));
        buttons.add(search);
        this.buttons = buttons;

        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setOpaque(false);
        top.add(heading, BorderLayout.NORTH);
        top.add(fields);
        top.add(buttons, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table));
    }

    private void button(JPanel panel, String text, Color background, Runnable action) {
        JButton b = new JButton(text);
        b.setBackground(background);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.addActionListener(e -> action.run());
        panel.add(b);
    }

    protected void addField(String label, JComponent input) {
        fields.add(new JLabel(label));
        fields.add(input);
        tint(input);
    }

    // gives panels and radio buttons the form's background color
    private void tint(Component c) {
        if (c instanceof JPanel || c instanceof JRadioButton) c.setBackground(light);
        if (c instanceof JPanel)
            for (Component child : ((JPanel) c).getComponents()) tint(child);
    }

    protected <X> X warn(String message) {
        JOptionPane.showMessageDialog(this, message);
        return null;
    }

    private void add() {
        int id = 1;
        for (T item : list) id = Math.max(id, idOf(item) + 1);
        T item = read(id);
        if (item == null) return;
        list.add(item);
        commit();
    }

    private void update() {
        int i = table.getSelectedRow();
        if (i < 0) { warn("Select a row first."); return; }
        i = table.convertRowIndexToModel(i);
        T item = read(idOf(list.get(i)));
        if (item == null) return;
        list.set(i, item);
        commit();
    }

    private void delete() {
        int i = table.getSelectedRow();
        if (i < 0) { warn("Select a row first."); return; }
        i = table.convertRowIndexToModel(i);
        if (!canDelete(list.get(i))) { warn("This record is used by other records, so it cannot be deleted."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this record?", "Confirm",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        list.remove(i);
        commit();
    }

    protected T selected() {
        int i = table.getSelectedRow();
        return i < 0 ? null : list.get(table.convertRowIndexToModel(i));
    }

    protected void extraButton(String text, Color background, Runnable action) {
        button(buttons, text, background, action);
    }

    private void commit() {
        Store.save(file, list);
        reset();
    }

    private void reset() {
        refresh();
        clear();
    }

    protected void refresh() {
        model.setRowCount(0);
        for (T item : list) model.addRow(row(item));
    }

    void onShow() { reset(); }
    boolean canDelete(T item) { return true; }
    abstract int idOf(T item);
    abstract Object[] row(T item);
    abstract T read(int id);
    abstract void fill(T item);
    abstract void clear();
}
