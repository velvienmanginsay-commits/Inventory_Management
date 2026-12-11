import javax.swing.*;

public class Inventorymanagement {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Inventory Management System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // I-center ang window

        JLabel label = new JLabel("Welcome to Inventory Management!", SwingConstants.CENTER);
        frame.add(label);

        frame.setVisible(true);
    }
}