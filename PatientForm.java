import javax.swing.*;
import java.time.LocalDate;

public class PatientForm extends BaseForm<Patient> {
    private final JTextField name = new JTextField(), phone = new JTextField();
    private final DatePicker dob = new DatePicker();
    private final EnumRadio<Gender> gender = new EnumRadio<>(Gender.class);

    PatientForm() {
        super("Patient", Store.PATIENTS, "ID", "Name", "Date of Birth", "Gender", "Phone");
        addField("Name", name);
        addField("Date of Birth", dob);
        addField("Gender", gender);
        addField("Phone", phone);
        refresh();
    }

    int idOf(Patient p) { return p.id; }

    Object[] row(Patient p) { return new Object[]{p.id, p.name, p.dob, p.gender, p.phone}; }

    Patient read(int id) {
        if (name.getText().isBlank() || dob.get() == null) return warn("Name and date of birth are required.");
        if (dob.get().toLocalDate().isAfter(LocalDate.now())) return warn("Date of birth cannot be in the future.");
        if (!phone.getText().trim().matches("\\d{11}")) return warn("Phone must be 11 digits.");
        return new Patient(id, name.getText().trim(), dob.get(), gender.get(), phone.getText().trim());
    }

    void fill(Patient p) {
        name.setText(p.name);
        dob.set(p.dob);
        gender.set(p.gender);
        phone.setText(p.phone);
    }

    void clear() {
        name.setText("");
        dob.set(null);
        gender.set(Gender.MALE);
        phone.setText("");
    }

    boolean canDelete(Patient p) {
        return Store.<Appointment>load(Store.APPOINTMENTS).stream().noneMatch(a -> a.patientId == p.id)
                && Store.<Bill>load(Store.BILLS).stream().noneMatch(b -> b.patientId == p.id);
    }
}
