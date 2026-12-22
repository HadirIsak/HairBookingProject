import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private final int id;
    private final String customerName;
    private final Hairdresser hairdresser;
    private final Treatment treatment;
    private final LocalDate date;
    private final LocalTime time;

    public Booking(int id, String customerName, Hairdresser hairdresser,
                   Treatment treatment, LocalDate date, LocalTime time) {
        this.id = id;
        this.customerName = customerName;
        this.hairdresser = hairdresser;
        this.treatment = treatment;
        this.date = date;
        this.time = time;
    }
    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public Treatment getTreatment() { return treatment; }
    public Hairdresser getHairdresser() { return hairdresser; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }

    @Override
    public String toString() {
        return String.format("#%d | %s | %s | %s | %s | %s | %d kr",
                id, customerName, hairdresser.getName(), date, time,
                treatment.getName(), treatment.getPrice());
    }
}