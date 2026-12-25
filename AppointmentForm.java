import javax.swing.*;
import java.awt.Color;

public class AppointmentForm extends BaseForm<Appointment> {
    private final JComboBox<Patient> patient = new JComboBox<>();
    private final JComboBox<Doctor> doctor = new JComboBox<>();
    private final DatePicker date = new DatePicker();
    private final JComboBox<String> time = new JComboBox<>(new String[]{
            "09:00", "10:00", "11:00", "12:00", "15:00", "16:00", "17:00"});
    private final EnumRadio<AppointmentStatus> status = new EnumRadio<>(AppointmentStatus.class);

    AppointmentForm() {
        super("Appointment", Store.APPOINTMENTS, "ID", "Patient", "Doctor", "Date", "Time", "Status");
        addField("Patient", patient);
        addField("Doctor", doctor);
        addField("Date", date);
        addField("Time", time);
        addField("Status", status);
        extraButton("Print Slip", new Color(21, 101, 192), this::slip);
        onShow();
    }

    @Override
    boolean canDelete(Appointment a) {
        return Store.<Prescription>load(Store.PRESCRIPTIONS).stream().noneMatch(p -> p.appointmentId == a.id);
    }

    // writes the selected appointment to a text file
    private void slip() {
        Appointment a = selected();
        if (a == null) { warn("Select an appointment first."); return; }
        Patient p = find(patient, a.patientId, true);
        Doctor d = find(doctor, a.doctorId, false);
        String text = "HOSPITAL APPOINTMENT SLIP\n"
                + "\nAppointment ID : " + a.id
                + "\nPatient        : " + p.name
                + "\nDoctor         : " + d.name + " (" + d.specialization + ")"
                + "\nDate and Time  : " + a.date + "  " + a.time
                + "\nStatus         : " + a.status
                + "\nFee            : " + d.fee + " Taka\n";
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("slip_" + a.id + ".txt"), text);
            warn(text + "\nSaved as slip_" + a.id + ".txt");
        } catch (java.io.IOException e) {
            warn("Could not save the slip.");
        }
    }

    @Override
    void onShow() {
        patient.removeAllItems();
        Store.<Patient>load(Store.PATIENTS).forEach(patient::addItem);
        doctor.removeAllItems();
        Store.<Doctor>load(Store.DOCTORS).forEach(doctor::addItem);
        refresh();
        clear();
    }

    int idOf(Appointment a) { return a.id; }

    Object[] row(Appointment a) {
        return new Object[]{a.id, find(patient, a.patientId, true), find(doctor, a.doctorId, false),
                a.date, a.time, a.status};
    }

    // returns the combo box item that has this id
    private <X> X find(JComboBox<X> box, int id, boolean isPatient) {
        for (int i = 0; i < box.getItemCount(); i++) {
            X x = box.getItemAt(i);
            int itemId = isPatient ? ((Patient) x).id : ((Doctor) x).id;
            if (itemId == id) return x;
        }
        return null;
    }

    Appointment read(int id) {
        Patient p = (Patient) patient.getSelectedItem();
        Doctor d = (Doctor) doctor.getSelectedItem();
        if (p == null || d == null || date.get() == null) return warn("Select patient, doctor and date.");
        String slot = (String) time.getSelectedItem();
        if (status.get() != AppointmentStatus.CANCELLED) {
            for (Appointment a : list) {
                if (a.id != id && a.doctorId == d.id && a.status != AppointmentStatus.CANCELLED
                        && a.date.toString().equals(date.get().toString()) && a.time.equals(slot))
                    return warn("This doctor is already booked at that time.");
            }
        }
        return new Appointment(id, p.id, d.id, date.get(), slot, status.get());
    }

    void fill(Appointment a) {
        patient.setSelectedItem(find(patient, a.patientId, true));
        doctor.setSelectedItem(find(doctor, a.doctorId, false));
        date.set(a.date);
        time.setSelectedItem(a.time);
        status.set(a.status);
    }

    void clear() {
        patient.setSelectedIndex(-1);
        doctor.setSelectedIndex(-1);
        date.set(null);
        time.setSelectedIndex(0);
        status.set(AppointmentStatus.SCHEDULED);
    }
}
