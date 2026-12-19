import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    // Singleton: All bookings and hairdressers are managed by a single instance of BookingManager.
    private static final BookingManager INSTANCE = new BookingManager();
    private final List<Booking> bookings = new ArrayList<>();
    private final List<Hairdresser> hairdressers = List.of(
            new Hairdresser(1, "Hadir"),
            new Hairdresser(2, "Gabriel"),
            new Hairdresser(3, "Ioannis"));
    private int nextId = 1;

    private BookingManager() { }
    public static BookingManager getInstance() {
        return INSTANCE; }
    public List<Hairdresser> getHairdressers() {
        return hairdressers; }
    public List<Booking> getBookings() {
        return List.copyOf(bookings); }

    public List<LocalTime> getAvailableTimes(Hairdresser hairdresser, LocalDate date) {
        List<LocalTime> times = new ArrayList<>();
        if (date.isBefore(LocalDate.now())) return times;
        for (int hour = 9; hour < 17; hour++) {
            LocalTime time = LocalTime.of(hour, 0);
            if (date.equals(LocalDate.now()) && !time.isAfter(LocalTime.now())) continue;
            boolean occupied = bookings.stream().anyMatch(b ->
                    b.getHairdresser().getId() == hairdresser.getId()
                            && b.getDate().equals(date) && b.getTime().equals(time));
            if (!occupied) times.add(time);
        }
        return times;
    }

    public Booking createBooking(String name, Hairdresser hairdresser, Treatment treatment,
                                 LocalDate date, LocalTime time) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Ange kundnamn.");
        if (!hairdressers.contains(hairdresser) || treatment == null)
            throw new IllegalArgumentException("Ogiltig frisör eller behandling.");
        if (!getAvailableTimes(hairdresser, date).contains(time))
            throw new IllegalArgumentException("Tiden är inte ledig eller giltig.");
        Booking booking = new Booking(nextId++, name.trim(), hairdresser, treatment, date, time);
        bookings.add(booking);
        return booking;
    }
    public boolean cancelBooking(int id) {
        return bookings.removeIf(b -> b.getId() == id);
    }
}