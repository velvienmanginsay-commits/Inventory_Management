import javax.swing.*;
import java.awt.*;

public class OrganizedFormDataTables{

    public static boolean validateInputs(JTextField id, JTextField name, JTextField category,
                                         JTextField qty, JTextField price, Component parent) {
        if (id.getText().trim().isEmpty() || name.getText().trim().isEmpty() ||
            category.getText().trim().isEmpty() || qty.getText().trim().isEmpty() ||
            price.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(parent, "Palihug sulati ang tanang fields!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            int q = Integer.parseInt(qty.getText().trim());
            double p = Double.parseDouble(price.getText().trim());
            if (q < 0 || p < 0) {
                JOptionPane.showMessageDialog(parent, "Dili pwede negative ang Quantity o Price!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "Numero lang ang ibutang sa Quantity ug Price!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}
