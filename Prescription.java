import java.io.Serializable;

// Belongs to one appointment
public class Prescription implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id, appointmentId;
    final Date date;
    final String medicine, notes;

    Prescription(int id, int appointmentId, Date date, String medicine, String notes) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.date = date;
        this.medicine = medicine;
        this.notes = notes;
    }
}
