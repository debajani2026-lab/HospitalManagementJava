import javax.swing.*;

public class DoctorForm extends BaseForm<Doctor> {
    private final JTextField name = new JTextField(), spec = new JTextField(),
            phone = new JTextField(), fee = new JTextField();

    private final JComboBox<Department> department = new JComboBox<>();

    DoctorForm() {
        super("Doctor", Store.DOCTORS, "ID", "Name", "Specialization", "Phone", "Fee", "Department");
        addField("Name", name);
        addField("Specialization", spec);
        addField("Phone", phone);
        addField("Consultation Fee", fee);
        addField("Department", department);
        onShow();
    }

    @Override
    void onShow() {
        department.removeAllItems();
        Store.<Department>load(Store.DEPARTMENTS).forEach(department::addItem);
        refresh();
        clear();
    }

    private Department find(int id) {
        for (int i = 0; i < department.getItemCount(); i++)
            if (department.getItemAt(i).id == id) return department.getItemAt(i);
        return null;
    }

    int idOf(Doctor d) { return d.id; }

    Object[] row(Doctor d) { return new Object[]{d.id, d.name, d.specialization, d.phone, d.fee, find(d.departmentId)}; }

    Doctor read(int id) {
        if (name.getText().isBlank()) return warn("Doctor name is required.");
        Department dept = (Department) department.getSelectedItem();
        if (dept == null) return warn("Add and select a department first.");
        try {
            double amount = Double.parseDouble(fee.getText().trim());
            if (amount < 0) return warn("Fee cannot be negative.");
            return new Doctor(id, name.getText().trim(), spec.getText().trim(), phone.getText().trim(), amount, dept.id);
        } catch (NumberFormatException e) {
            return warn("Fee must be a number.");
        }
    }

    void fill(Doctor d) {
        name.setText(d.name);
        spec.setText(d.specialization);
        phone.setText(d.phone);
        fee.setText(String.valueOf(d.fee));
        department.setSelectedItem(find(d.departmentId));
    }

    void clear() {
        for (JTextField f : new JTextField[]{name, spec, phone, fee}) f.setText("");
        department.setSelectedIndex(-1);
    }

    boolean canDelete(Doctor d) {
        return Store.<Appointment>load(Store.APPOINTMENTS).stream().noneMatch(a -> a.doctorId == d.id);
    }
}
