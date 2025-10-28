import javax.swing.*;
import java.awt.*;

public class AdminLogin extends JFrame {
    public AdminLogin(BookingManager manager) {
        setTitle("Admin Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel title = new JLabel("Admin Login", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setBounds(80, 20, 240, 40);
        add(title);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(70, 80, 100, 25);
        add(userLbl);

        JTextField userTxt = new JTextField();
        userTxt.setBounds(160, 80, 150, 25);
        add(userTxt);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(70, 120, 100, 25);
        add(passLbl);

        JPasswordField passTxt = new JPasswordField();
        passTxt.setBounds(160, 120, 150, 25);
        add(passTxt);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 160, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            if (userTxt.getText().equals("admin") && new String(passTxt.getPassword()).equals("admin123")) {
                new AdminPanel(manager).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }
        });

        setVisible(true);
    }
}

