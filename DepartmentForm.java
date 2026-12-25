import javax.swing.*;

public class DepartmentForm extends BaseForm<Department> {
    private final JTextField name = new JTextField(), location = new JTextField(), contact = new JTextField();

    DepartmentForm() {
        super("Department", Store.DEPARTMENTS, "ID", "Name", "Location", "Contact");
        addField("Name", name);
        addField("Location", location);
        addField("Contact Number", contact);
        refresh();
    }

    int idOf(Department d) { return d.id; }

    Object[] row(Department d) { return new Object[]{d.id, d.name, d.location, d.contact}; }

    Department read(int id) {
        if (name.getText().isBlank()) return warn("Department name is required.");
        return new Department(id, name.getText().trim(), location.getText().trim(), contact.getText().trim());
    }

    void fill(Department d) {
        name.setText(d.name);
        location.setText(d.location);
        contact.setText(d.contact);
    }

    void clear() {
        for (JTextField f : new JTextField[]{name, location, contact}) f.setText("");
    }

    @Override
    boolean canDelete(Department d) {
        return Store.<Doctor>load(Store.DOCTORS).stream().noneMatch(x -> x.departmentId == d.id);
    }
}
