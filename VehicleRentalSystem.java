import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// ---------- Abstract Class ----------
abstract class Vehicle {
    protected String type;
    protected double ratePerDay;

    public abstract double calculateRent(int days);

    public String getType() {
        return type;
    }
}

// ---------- Inheritance ----------
class Car extends Vehicle {
    public Car() {
        type = "Car";
        ratePerDay = 1000;
    }

    @Override
    public double calculateRent(int days) {
        return ratePerDay * days;
    }
}

class Bike extends Vehicle {
    public Bike() {
        type = "Bike";
        ratePerDay = 500;
    }

    @Override
    public double calculateRent(int days) {
        return ratePerDay * days;
    }
}

// ---------- Main GUI Class ----------
public class VehicleRentalSystem extends JFrame implements ActionListener {

    JTextField nameField, daysField;
    JComboBox<String> vehicleBox;
    JTextArea outputArea;
    JButton calculateBtn;

    public VehicleRentalSystem() {

        setTitle("Vehicle Rental System");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // -------- Form Panel --------
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Customer Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Vehicle Type:"));
        vehicleBox = new JComboBox<>(new String[]{"Car", "Bike"});
        panel.add(vehicleBox);

        panel.add(new JLabel("Rental Days:"));
        daysField = new JTextField();
        panel.add(daysField);

        calculateBtn = new JButton("Calculate Rent");
        calculateBtn.addActionListener(this);
        panel.add(calculateBtn);

        add(panel, BorderLayout.NORTH);

        // -------- Output Area --------
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    // ---------- Button Action ----------
    @Override
    public void actionPerformed(ActionEvent e) {

        // Multithreading example
        new Thread(() -> {
            try {
                Thread.sleep(500); // simulate processing

                String name = nameField.getText().trim();
                if (name.isEmpty()) {
                    throw new Exception("Name cannot be empty!");
                }

                int days = Integer.parseInt(daysField.getText());
                if (days <= 0) {
                    throw new Exception("Days must be greater than 0");
                }

                Vehicle vehicle;
                if (vehicleBox.getSelectedItem().equals("Car")) {
                    vehicle = new Car();
                } else {
                    vehicle = new Bike();
                }

                double amount = vehicle.calculateRent(days);

                outputArea.setText(
                        "Customer Name: " + name +
                        "\nVehicle Type: " + vehicle.getType() +
                        "\nDays: " + days +
                        "\nRate per Day: ₹" + vehicle.ratePerDay +
                        "\n------------------------" +
                        "\nTotal Rent: ₹" + amount
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid number of days",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }).start();
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VehicleRentalSystem().setVisible(true);
        });
    }
}
