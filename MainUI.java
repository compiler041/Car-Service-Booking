import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.util.Date;

public class MainUI extends JFrame {
    private BookingManager manager = new BookingManager();

    public MainUI() {
        setTitle("Car Service Booking System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(new Color(235, 245, 255));
        setLayout(null);

        JLabel title = new JLabel("Car Service Booking System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setBounds(0, 30, getWidth(), 50);
        add(title);

        JLabel nameLbl = new JLabel("Full Name:");
        JLabel numLbl = new JLabel("Car Number:");
        JLabel brandLbl = new JLabel("Brand:");
        JLabel modelLbl = new JLabel("Model:");
        JLabel dateLbl = new JLabel("Service Date:");

        JTextField nameTxt = new JTextField();
        JTextField numTxt = new JTextField();
        JTextField brandTxt = new JTextField();
        JTextField modelTxt = new JTextField();

        Date init = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel(init, null, null, java.util.Calendar.DAY_OF_MONTH));
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(editor);

        JButton checkBtn = new JButton("Check Availability");
        JButton bookBtn = new JButton("Book Now");
        JButton adminBtn = new JButton("Admin Login");

        int x = 400, y = 150, w = 150, h = 25;
        nameLbl.setBounds(x, y, w, h); nameTxt.setBounds(x + 160, y, 250, h);
        numLbl.setBounds(x, y + 40, w, h); numTxt.setBounds(x + 160, y + 40, 250, h);
        brandLbl.setBounds(x, y + 80, w, h); brandTxt.setBounds(x + 160, y + 80, 250, h);
        modelLbl.setBounds(x, y + 120, w, h); modelTxt.setBounds(x + 160, y + 120, 250, h);
        dateLbl.setBounds(x, y + 160, w, h); dateSpinner.setBounds(x + 160, y + 160, 250, h);
        checkBtn.setBounds(x + 160, y + 210, 150, 30);
        bookBtn.setBounds(x + 320, y + 210, 150, 30);
        adminBtn.setBounds(x + 240, y + 260, 150, 30);

        add(nameLbl); add(nameTxt);
        add(numLbl); add(numTxt);
        add(brandLbl); add(brandTxt);
        add(modelLbl); add(modelTxt);
        add(dateLbl); add(dateSpinner);
        add(checkBtn); add(bookBtn); add(adminBtn);

        checkBtn.addActionListener(e -> {
            LocalDate d = Instant.ofEpochMilli(((Date) dateSpinner.getValue()).getTime())
                    .atZone(ZoneId.systemDefault()).toLocalDate();
            if (manager.isAvailable(d))
                JOptionPane.showMessageDialog(this, "Slots available on " + d);
            else
                JOptionPane.showMessageDialog(this, "No slots! Next available: " + manager.nextAvailable(d.plusDays(1)));
        });

        bookBtn.addActionListener(e -> {
            LocalDate d = Instant.ofEpochMilli(((Date) dateSpinner.getValue()).getTime())
                    .atZone(ZoneId.systemDefault()).toLocalDate();
            Booking b = new Booking(nameTxt.getText(), numTxt.getText(), brandTxt.getText(), modelTxt.getText(), d);
            if (manager.addBooking(b))
                JOptionPane.showMessageDialog(this, "Booking Successful!");
            else
                JOptionPane.showMessageDialog(this, "Date Full! Next available: " + manager.nextAvailable(d.plusDays(1)));
        });

        adminBtn.addActionListener(e -> new AdminLogin(manager));
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new MainUI().setVisible(true));
    }
}
