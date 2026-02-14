import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CabBookingGUI extends JFrame implements ActionListener {

    JTextField nameField, phoneField, distanceField;
    JPasswordField passwordField;
    JButton registerBtn, loginBtn, bookBtn;
    int loggedInUserId=-1;
    JComboBox<String> startBox, destBox;


    public CabBookingGUI() {

        setTitle("Uber Cab Booking System");
        setSize(500, 400);
        setLocationRelativeTo(null); // center screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        
        JLabel title = new JLabel("Online Cab Booking System");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;

        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(15);
        panel.add(nameField, gbc);

        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Phone:"), gbc);

        gbc.gridx = 1;
        phoneField = new JTextField(15);
        panel.add(phoneField, gbc);

        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        
        gbc.gridx = 0; gbc.gridy = 4;
        registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(0, 153, 76));
        registerBtn.setForeground(Color.WHITE);
        panel.add(registerBtn, gbc);

        gbc.gridx = 1;
        loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(0, 102, 204));
        loginBtn.setForeground(Color.WHITE);
        panel.add(loginBtn, gbc);

        String[] keralaCities = {
        "Kochi",
        "Trivandrum",
        "Kozhikode",
        "Thrissur",
        "Kollam",
        "Alappuzha",
        "Kannur"
};

startBox = new JComboBox<>(keralaCities);
destBox = new JComboBox<>(keralaCities);


        
        gbc.gridx = 0;
gbc.gridy++;
panel.add(new JLabel("Starting Point:"), gbc);

gbc.gridx = 1;
panel.add(startBox, gbc);

gbc.gridx = 0;
gbc.gridy++;
panel.add(new JLabel("Destination:"), gbc);

gbc.gridx = 1;
panel.add(destBox, gbc);


        
        gbc.gridx = 0; 
        gbc.gridy++;
        gbc.gridwidth = 2;
        bookBtn = new JButton("Book Cab");
        bookBtn.setBackground(new Color(204, 0, 0));
        bookBtn.setForeground(Color.WHITE);
        panel.add(bookBtn, gbc);

        add(panel);

        
        registerBtn.addActionListener(this);
        loginBtn.addActionListener(this);
        bookBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == registerBtn) {
           String name = nameField.getText();
String phone = phoneField.getText();
String password = new String(passwordField.getPassword());

UserDAO.register(name, phone, password);

JOptionPane.showMessageDialog(this, "Registration Successful!");
clearFields();
        }

        if (e.getSource() == loginBtn) {

    String phone = phoneField.getText();
    String password = new String(passwordField.getPassword());

    loggedInUserId = UserDAO.login(phone, password);

    if (loggedInUserId != -1) {
        JOptionPane.showMessageDialog(this, "Login Successful!");
    } else {
        JOptionPane.showMessageDialog(this, "Invalid Credentials!");
    }
}


        if (e.getSource() == bookBtn) {
            if (loggedInUserId == -1) {
    JOptionPane.showMessageDialog(this, "Please login first!");
    return;
}

String start = (String) startBox.getSelectedItem();
String dest = (String) destBox.getSelectedItem();

if (start.equals(dest)) {
    JOptionPane.showMessageDialog(this,
            "Starting and Destination cannot be same!");
    return;
}

double distance = getDistance(start, dest);
double farePerKm = 12;
double totalFare = distance * farePerKm;

BookingDAO.bookRide(loggedInUserId, start, dest, distance, totalFare);


JOptionPane.showMessageDialog(this,
        "Booking Successful!" +
        "\nFrom: " + start +
        "\nTo: " + dest +
        "\nDistance: " + distance + " km" +
        "\nTotal Fare: ₹" + totalFare);

        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        passwordField.setText("");
    }

    public static void main(String[] args) {
        new CabBookingGUI();
    }
    private double getDistance(String start, String dest) {

    if ((start.equals("Kochi") && dest.equals("Trivandrum")) ||
        (start.equals("Trivandrum") && dest.equals("Kochi")))
        return 200;

    if ((start.equals("Kochi") && dest.equals("Kozhikode")) ||
        (start.equals("Kozhikode") && dest.equals("Kochi")))
        return 180;

    if ((start.equals("Kochi") && dest.equals("Thrissur")) ||
        (start.equals("Thrissur") && dest.equals("Kochi")))
        return 85;

    if ((start.equals("Kochi") && dest.equals("Alappuzha")) ||
        (start.equals("Alappuzha") && dest.equals("Kochi")))
        return 55;

    if ((start.equals("Kozhikode") && dest.equals("Kannur")) ||
        (start.equals("Kannur") && dest.equals("Kozhikode")))
        return 90;

    return 150;
}

}
