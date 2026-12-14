import java.awt.Component;
import javax.swing.JOptionPane;

public class Successanderrormessages {

    // Method for Success Messages (Info Icon)
    public static void showSuccess(Component parent, String message) {
        JOptionPane.showMessageDialog(
            parent, 
            message, 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Method for Error Messages (Red X Icon)
    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(
            parent, 
            message, 
            "Error", 
            JOptionPane.ERROR_MESSAGE
        );
    }
}