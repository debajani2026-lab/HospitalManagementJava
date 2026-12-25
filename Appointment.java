import java.io.Serializable;

// Link entity: connects one Patient with one Doctor
public class Appointment implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id, patientId, doctorId;
    final Date date;
    final String time;
    final AppointmentStatus status;

    Appointment(int id, int patientId, int doctorId, Date date, String time, AppointmentStatus status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.status = status;
    }
}
