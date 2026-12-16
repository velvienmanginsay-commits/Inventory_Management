import java.awt.Component;
import javax.swing.JOptionPane;

public class Confirmationdialog {

    // 1. Confirmation sa pag-Add / Save
    public static boolean confirmAdd(Component parent, String itemName) {
        int choice = JOptionPane.showConfirmDialog(
            parent,
            "Sigurado ka nga gusto nimo i-save ang '" + itemName + "' sa inventory?",
            "Confirm Add Item",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return choice == JOptionPane.YES_OPTION;
    }

    // 2. Confirmation sa pag-Update
    public static boolean confirmUpdate(Component parent, String itemName) {
        int choice = JOptionPane.showConfirmDialog(
            parent,
            "Sigurado ka nga gusto nimo i-update ang '" + itemName + "'?",
            "Confirm Update",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return choice == JOptionPane.YES_OPTION;
    }

    // 3. Confirmation sa pag-Delete
    public static boolean confirmDelete(Component parent, String itemName) {
        int choice = JOptionPane.showConfirmDialog(
            parent,
            "Sigurado ka nga gusto nimo i-delete ang '" + itemName + "'?\nDili na kini mabalik.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        return choice == JOptionPane.YES_OPTION;
    }

    // 4. Confirmation sa pag-Clear sa form
    public static boolean confirmClear(Component parent) {
        int choice = JOptionPane.showConfirmDialog(
            parent,
            "Gusto nimo i-clear ang tanang nakasulat sa form?",
            "Confirm Clear",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return choice == JOptionPane.YES_OPTION;
    }

    // 5. Confirmation sa pag-Logout
    public static boolean confirmLogout(Component parent) {
        int choice = JOptionPane.showConfirmDialog(
            parent,
            "Sigurado ka nga gusto na ka mo-logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return choice == JOptionPane.YES_OPTION;
    }
}