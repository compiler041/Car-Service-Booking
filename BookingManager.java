import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class BookingManager {
    private final Path file = Paths.get("bookings.txt");
    private final int maxSlots = 5;
    private final List<Booking> bookings = new ArrayList<>();

    public BookingManager() {
        try {
            if (!Files.exists(file)) Files.createFile(file);
            load();
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void load() throws IOException {
        bookings.clear();
        for (String line : Files.readAllLines(file)) {
            Booking b = Booking.deserialize(line);
            if (b != null) bookings.add(b);
        }
    }

    public synchronized void saveAll() {
        try (BufferedWriter bw = Files.newBufferedWriter(file)) {
            for (Booking b : bookings) {
                bw.write(b.serialize());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public synchronized boolean addBooking(Booking b) {
        if (!isAvailable(b.getServiceDate())) return false;
        bookings.add(b);
        saveAll();
        return true;
    }

    public synchronized boolean isAvailable(LocalDate d) {
        return bookings.stream().filter(x -> x.getServiceDate().equals(d)).count() < maxSlots;
    }

    public synchronized LocalDate nextAvailable(LocalDate d) {
        LocalDate temp = d;
        while (!isAvailable(temp)) temp = temp.plusDays(1);
        return temp;
    }

    public synchronized List<Booking> getAll() {
        return new ArrayList<>(bookings);
    }

    public synchronized void deleteBooking(int index) {
        if (index >= 0 && index < bookings.size()) {
            bookings.remove(index);
            saveAll();
        }
    }
}
