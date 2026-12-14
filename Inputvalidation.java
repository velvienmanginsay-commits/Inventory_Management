import javax.swing.JOptionPane;
import javax.swing.JTextField;

// Method that checks whether all user inputs are valid
private boolean validateInputs(JTextField txtName, JTextField txtCategory, JTextField txtQuantity, JTextField txtPrice) {

    // 1. Check if any field is empty
    if (txtName.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the Item Name.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        txtName.requestFocus();
        return false;
    }

    if (txtCategory.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the Category.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        txtCategory.requestFocus();
        return false;
    }

    if (txtQuantity.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the Quantity.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        txtQuantity.requestFocus();
        return false;
    }

    if (txtPrice.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the Price.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        txtPrice.requestFocus();
        return false;
    }

    // 2. Check if Quantity is a valid integer and is not negative
    try {
        int qty = Integer.parseInt(txtQuantity.getText().trim());

        if (qty < 0) {
            JOptionPane.showMessageDialog(this, "Quantity cannot be negative (-).", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtQuantity.requestFocus();
            return false;
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Quantity must be a whole number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        txtQuantity.requestFocus();
        return false;
    }

    // 3. Check if Price is a valid number (Double) and is not negative or zero
    try {
        double price = Double.parseDouble(txtPrice.getText().trim());

        if (price <= 0) {
            JOptionPane.showMessageDialog(this, "Price must be greater than 0.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtPrice.requestFocus();
            return false;
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Price must be a valid number (e.g., 150.50).", "Validation Error", JOptionPane.ERROR_MESSAGE);
        txtPrice.requestFocus();
        return false;
    }

    // If all inputs are valid, return true
    return true;
}