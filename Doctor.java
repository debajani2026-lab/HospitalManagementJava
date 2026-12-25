import java.io.Serializable;

public class Doctor implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id;
    final int departmentId;
    final String name, specialization, phone;
    final double fee;

    Doctor(int id, String name, String specialization, String phone, double fee, int departmentId) {
        this.departmentId = departmentId;
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
        this.fee = fee;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
