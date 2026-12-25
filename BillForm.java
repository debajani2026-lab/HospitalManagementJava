import javax.swing.*;

public class BillForm extends BaseForm<Bill> {
    private final JComboBox<Patient> patient = new JComboBox<>();
    private final DatePicker date = new DatePicker();
    private final JTextField amount = new JTextField();
    private final EnumRadio<PaymentStatus> status = new EnumRadio<>(PaymentStatus.class);

    BillForm() {
        super("Billing", Store.BILLS, "ID", "Patient", "Date", "Amount", "Status");
        addField("Patient", patient);
        addField("Date", date);
        addField("Amount", amount);
        addField("Payment Status", status);
        onShow();
    }

    @Override
    void onShow() {
        patient.removeAllItems();
        Store.<Patient>load(Store.PATIENTS).forEach(patient::addItem);
        refresh();
        clear();
    }

    private Patient find(int id) {
        for (int i = 0; i < patient.getItemCount(); i++)
            if (patient.getItemAt(i).id == id) return patient.getItemAt(i);
        return null;
    }

    int idOf(Bill b) { return b.id; }

    Object[] row(Bill b) { return new Object[]{b.id, find(b.patientId), b.date, b.amount, b.status}; }

    Bill read(int id) {
        Patient p = (Patient) patient.getSelectedItem();
        if (p == null || date.get() == null) return warn("Select a patient and a date.");
        try {
            double value = Double.parseDouble(amount.getText().trim());
            if (value <= 0) return warn("Amount must be more than zero.");
            return new Bill(id, p.id, date.get(), value, status.get());
        } catch (NumberFormatException e) {
            return warn("Amount must be a number.");
        }
    }

    void fill(Bill b) {
        patient.setSelectedItem(find(b.patientId));
        date.set(b.date);
        amount.setText(String.valueOf(b.amount));
        status.set(b.status);
    }

    void clear() {
        patient.setSelectedIndex(-1);
        date.set(null);
        amount.setText("");
        status.set(PaymentStatus.UNPAID);
    }
}
