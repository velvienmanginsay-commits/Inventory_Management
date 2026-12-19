import javax.swing.*;

public class Inputvalidation {

    public static void main(String[] args) {
        // call your validation methods here for testing
        // e.g. validateName("John");
    }

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name cannot be empty",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void validateQuantity(String qty) {
        try {
            int n = Integer.parseInt(qty);
            if (n <= 0) {
                JOptionPane.showMessageDialog(null, "Quantity must be positive",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Quantity must be a number",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void validatePrice(String price) {
        try {
            double p = Double.parseDouble(price);
            if (p < 0) {
                JOptionPane.showMessageDialog(null, "Price cannot be negative",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Price must be a number",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
