import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminPanel extends JFrame {
    private DefaultTableModel model;
    private JTable table;
    private BookingManager manager;

    public AdminPanel(BookingManager manager) {
        this.manager = manager;
        setTitle("Admin Dashboard - All Bookings");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.white);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"Date", "Full Name", "Car No", "Brand", "Model"}, 0);
        table = new JTable(model);
        loadData();

        JPanel top = new JPanel();
        top.setBackground(new Color(200, 220, 255));
        top.add(new JLabel("All Bookings"));
        JButton delBtn = new JButton("Delete Selected");
        top.add(delBtn);
        JButton refreshBtn = new JButton("Refresh");
        top.add(refreshBtn);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                manager.deleteBooking(row);
                loadData();
            }
        });

        refreshBtn.addActionListener(e -> loadData());
    }

    private void loadData() {
        model.setRowCount(0);
        List<Booking> list = manager.getAll();
        for (Booking b : list) {
            model.addRow(new Object[]{b.getServiceDate(), b.getFullName(), b.getCarNumber(), b.getBrand(), b.getModel()});
        }
    }
}
