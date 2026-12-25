import javax.swing.*;

public class PrescriptionForm extends BaseForm<Prescription> {
    private final JComboBox<String> appointment = new JComboBox<>();
    private final DatePicker date = new DatePicker();
    private final JTextField medicine = new JTextField(), notes = new JTextField();

    PrescriptionForm() {
        super("Prescription", Store.PRESCRIPTIONS, "ID", "Appointment", "Date", "Medicine", "Notes");
        addField("Appointment", appointment);
        addField("Date", date);
        addField("Medicine", medicine);
        addField("Notes", notes);
        onShow();
    }

    @Override
    void onShow() {
        appointment.removeAllItems();
        var patients = Store.<Patient>load(Store.PATIENTS);
        for (Appointment a : Store.<Appointment>load(Store.APPOINTMENTS)) {
            String name = patients.stream().filter(p -> p.id == a.patientId)
                    .map(p -> p.name).findFirst().orElse("?");
            appointment.addItem(a.id + " - " + name + " (" + a.date + ")");
        }
        refresh();
        clear();
    }

    private String label(int appointmentId) {
        for (int i = 0; i < appointment.getItemCount(); i++)
            if (appointment.getItemAt(i).startsWith(appointmentId + " - ")) return appointment.getItemAt(i);
        return null;
    }

    int idOf(Prescription p) { return p.id; }

    Object[] row(Prescription p) {
        return new Object[]{p.id, label(p.appointmentId), p.date, p.medicine, p.notes};
    }

    Prescription read(int id) {
        String selected = (String) appointment.getSelectedItem();
        if (selected == null || date.get() == null || medicine.getText().isBlank())
            return warn("Appointment, date and medicine are required.");
        int appointmentId = Integer.parseInt(selected.split(" - ")[0]);
        return new Prescription(id, appointmentId, date.get(), medicine.getText().trim(), notes.getText().trim());
    }

    void fill(Prescription p) {
        appointment.setSelectedItem(label(p.appointmentId));
        date.set(p.date);
        medicine.setText(p.medicine);
        notes.setText(p.notes);
    }

    void clear() {
        appointment.setSelectedIndex(-1);
        date.set(null);
        medicine.setText("");
        notes.setText("");
    }
}
