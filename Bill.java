import java.io.Serializable;

// Belongs to one patient
public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id, patientId;
    final Date date;
    final double amount;
    final PaymentStatus status;

    Bill(int id, int patientId, Date date, double amount, PaymentStatus status) {
        this.id = id;
        this.patientId = patientId;
        this.date = date;
        this.amount = amount;
        this.status = status;
    }
}
