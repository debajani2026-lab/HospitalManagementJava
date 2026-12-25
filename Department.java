import java.io.Serializable;

public class Department implements Serializable {
    private static final long serialVersionUID = 1L;
    final int id;
    final String name, location, contact;

    Department(int id, String name, String location, String contact) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.contact = contact;
    }

    @Override
    public String toString() {
        return name;
    }
}
