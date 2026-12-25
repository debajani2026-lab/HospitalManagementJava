import java.io.*;
import java.util.ArrayList;

// Saves and loads records using object serialization
public class Store {
    static final String DEPARTMENTS = "departments.dat";
    static final String PRESCRIPTIONS = "prescriptions.dat";
    static final String BILLS = "bills.dat";
    static final String PATIENTS = "patients.dat";
    static final String DOCTORS = "doctors.dat";
    static final String APPOINTMENTS = "appointments.dat";

    @SuppressWarnings("unchecked")
    static <T> ArrayList<T> load(String file) {
        if (!new File(file).exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<T>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Cannot read " + file, e);
        }
    }

    static <T> void save(String file, ArrayList<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(list);
        } catch (IOException e) {
            throw new RuntimeException("Cannot save " + file, e);
        }
    }
}
