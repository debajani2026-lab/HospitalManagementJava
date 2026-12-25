import java.io.Serializable;
import java.time.LocalDate;

public class Date implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int day, month, year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public static Date from(LocalDate d) {
        return new Date(d.getDayOfMonth(), d.getMonthValue(), d.getYear());
    }

    public LocalDate toLocalDate() {
        return LocalDate.of(year, month, day);
    }

    @Override
    public String toString() {
        return toLocalDate().toString();
    }
}
