import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Booking {
    private String fullName;
    private String carNumber;
    private String brand;
    private String model;
    private LocalDate serviceDate;

    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_LOCAL_DATE;

    public Booking(String fullName, String carNumber, String brand, String model, LocalDate serviceDate) {
        this.fullName = fullName;
        this.carNumber = carNumber;
        this.brand = brand;
        this.model = model;
        this.serviceDate = serviceDate;
    }

    public String getFullName() { return fullName; }
    public String getCarNumber() { return carNumber; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public LocalDate getServiceDate() { return serviceDate; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setCarNumber(String carNumber) { this.carNumber = carNumber; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setServiceDate(LocalDate date) { this.serviceDate = date; }

    public String serialize() {
        return String.join(",", serviceDate.format(DF), escape(fullName), escape(carNumber), escape(brand), escape(model));
    }

    public static Booking deserialize(String line) {
        String[] p = line.split(",", -1);
        if (p.length < 5) return null;
        LocalDate d = LocalDate.parse(p[0], DF);
        return new Booking(unescape(p[1]), unescape(p[2]), unescape(p[3]), unescape(p[4]), d);
    }

    private static String escape(String s) { return s.replace(",", "&#44;"); }
    private static String unescape(String s) { return s.replace("&#44;", ","); }

    @Override
    public String toString() {
        return serviceDate + " | " + fullName + " | " + carNumber + " | " + brand + " | " + model;
    }
}
