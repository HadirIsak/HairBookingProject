
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {

    private static final BookingManager INSTANCE = new BookingManager();

    private final List<Booking> bookings = new ArrayList<>();

    private final List<Hairdresser> hairdressers = List.of(
            new Hairdresser(1, "Hadir"),
            new Hairdresser(2, "Gabriel"),
            new Hairdresser(3, "Ioannis")
    );

    private int nextId = 1;

    private BookingManager() {
    }

    public static BookingManager getInstance() {
        return INSTANCE;
    }

    public List<Hairdresser> getHairdressers() {
        return List.copyOf(hairdressers);
    }

    public List<Booking> getBookings() {
        return List.copyOf(bookings);
    }

    public List<LocalTime> getAvailableTimes(Hairdresser hairdresser, LocalDate date) {

        if (hairdresser == null || date == null) {
            throw new IllegalArgumentException("Frisör och datum måste anges.");
        }

        List<LocalTime> availableTimes = new ArrayList<>();

        if (date.isBefore(LocalDate.now())) {
            return availableTimes;
        }

        for (int hour = 9; hour < 17; hour++) {

            LocalTime time = LocalTime.of(hour, 0);

            if (date.equals(LocalDate.now()) && !time.isAfter(LocalTime.now())) {
                continue;
            }

            boolean occupied = bookings.stream().anyMatch(booking ->
                    booking.getHairdresser().getId() == hairdresser.getId()
                            && booking.getDate().equals(date)
                            && booking.getTime().equals(time)
            );

            if (!occupied) {
                availableTimes.add(time);
            }
        }

        return availableTimes;
    }

    public Booking createBooking(String name, Hairdresser hairdresser, Treatment treatment,
                                 LocalDate date, LocalTime time) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ange kundnamn.");
        }

        if (hairdresser == null || !hairdressers.contains(hairdresser) || treatment == null) {
            throw new IllegalArgumentException("Ogiltig frisör eller behandling.");
        }

        if (date == null || time == null) {
            throw new IllegalArgumentException("Datum och tid måste anges.");
        }

        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Datumet har passerat.");
        }

        if (!getAvailableTimes(hairdresser, date).contains(time)) {
            throw new IllegalArgumentException("Tiden är inte ledig eller giltig.");
        }

        Booking booking = new Booking(
                nextId++,
                name.trim(),
                hairdresser,
                treatment,
                date,
                time
        );

        bookings.add(booking);

        return booking;
    }

    public boolean cancelBooking(int id) {
        return bookings.removeIf(booking -> booking.getId() == id);
    }
}
