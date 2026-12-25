import java.io.Serializable;

public class Patient implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id;
    final String name, phone;
    final Date dob;
    final Gender gender;

    Patient(int id, String name, Date dob, Gender gender, String phone) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
