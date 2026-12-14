import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class OrganizedFormDataTables {
    private static JTextField txtId, txtName, txtCategory, txtQty, txtPrice;
    private static DefaultTableModel tableModel;
    private static JTable table;
    private static JFrame frame;

    public static void main(String[] args) {
        frame = new JFrame("Inventory System - Manage Items");
        frame.setSize(850, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // SIDEBAR NAVIGATION (Parehas sa Dashboard.java)
        JPanel navPanel = new JPanel(new GridLayout(6, 1, 8, 12));
        navPanel.setBackground(new Color(30, 41, 59));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        navPanel.setPreferredSize(new Dimension(190, 0));

        JLabel brand = new JLabel("INVENTORY", SwingConstants.CENTER);
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnManage = new JButton("Manage Items");
        JButton btnLogout = new JButton("Logout");

        btnManage.setBackground(new Color(37, 99, 235));
        btnManage.setForeground(Color.WHITE);

        navPanel.add(brand);
        navPanel.add(btnDashboard);
        navPanel.add(btnManage);
        navPanel.add(new JLabel()); // Spacer
        navPanel.add(new JLabel()); // Spacer
        navPanel.add(btnLogout);

        // MAIN CONTENT AREA
        JPanel mainContent = new JPanel(new BorderLayout(10, 10));
        mainContent.setBackground(new Color(248, 250, 252));
        mainContent.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ORGANIZED FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Product Information Form"));

        txtId = new JTextField();
        txtName = new JTextField();
        txtCategory = new JTextField();
        txtQty = new JTextField();
        txtPrice = new JTextField();

        formPanel.add(new JLabel("Item ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Item Name:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Category:"));
        formPanel.add(txtCategory);
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(txtQty);
        formPanel.add(new JLabel("Price (PHP):"));
        formPanel.add(txtPrice);
        formPanel.add(new JLabel()); // Spacer
        formPanel.add(new JLabel()); // Spacer

        // ACTION BUTTONS
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnPanel.setOpaque(false);
        JButton btnAdd = new JButton("Add Item");
        JButton btnUpdate = new JButton("Update Item");
        JButton btnDelete = new JButton("Delete Item");
        JButton btnClear = new JButton("Clear Form");

        btnAdd.setBackground(new Color(16, 185, 129));
        btnAdd.setForeground(Color.WHITE);
        btnUpdate.setBackground(new Color(59, 130, 246));
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(239, 68, 68));
        btnDelete.setForeground(Color.WHITE);

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        JPanel topSection = new JPanel(new BorderLayout(5, 5));
        topSection.setOpaque(false);
        topSection.add(formPanel, BorderLayout.CENTER);
        topSection.add(btnPanel, BorderLayout.SOUTH);

        // ORGANIZED DATA TABLE
        String[] columns = {"Item ID", "Item Name", "Category", "Quantity", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Inventory Records Table"));

        // Click row to populate form fields
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtCategory.setText(tableModel.getValueAt(row, 2).toString());
                txtQty.setText(tableModel.getValueAt(row, 3).toString());
                txtPrice.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        // ADD BUTTON (With Validation + Success Message)
        btnAdd.addActionListener(e -> {
            if (!validateInputs()) return;
            tableModel.addRow(new Object[]{
                txtId.getText().trim(),
                txtName.getText().trim(),
                txtCategory.getText().trim(),
                Integer.parseInt(txtQty.getText().trim()),
                Double.parseDouble(txtPrice.getText().trim())
            });
            JOptionPane.showMessageDialog(frame, "Malampusong nadugang ang item!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        });

        // UPDATE BUTTON (With Confirmation Dialog)
        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(frame, "Pagpili usa og item sa table nga i-update!", "Selection Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!validateInputs()) return;

            int confirm = JOptionPane.showConfirmDialog(frame, "Sigurado ka nga i-update kini nga record?", "Confirm Update", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                tableModel.setValueAt(txtId.getText().trim(), row, 0);
                tableModel.setValueAt(txtName.getText().trim(), row, 1);
                tableModel.setValueAt(txtCategory.getText().trim(), row, 2);
                tableModel.setValueAt(Integer.parseInt(txtQty.getText().trim()), row, 3);
                tableModel.setValueAt(Double.parseDouble(txtPrice.getText().trim()), row, 4);
                JOptionPane.showMessageDialog(frame, "Na-update na ang record!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
            }
        });

        // DELETE BUTTON (With Confirmation Dialog)
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(frame, "Pagpili usa og item sa table nga i-delete!", "Selection Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(frame, "Sigurado ka nga i-delete kini nga item?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                tableModel.removeRow(row);
                JOptionPane.showMessageDialog(frame, "Na-delete na ang item!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
            }
        });

        btnClear.addActionListener(e -> clearForm());

        // NAVIGATION BUTTON ACTIONS
        btnDashboard.addActionListener(e -> {
            frame.dispose();
            Dashboard.main(null); // Balik sa Dashboard
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(frame, "Sigurado ka nga mo-logout?", "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose();
                LoginForm.main(null); // Balik sa LoginForm
            }
        });

        mainContent.add(topSection, BorderLayout.NORTH);
        mainContent.add(scrollPane, BorderLayout.CENTER);

        frame.add(navPanel, BorderLayout.WEST);
        frame.add(mainContent, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // INPUT VALIDATION
    private static boolean validateInputs() {
        if (txtId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty() ||
            txtCategory.getText().trim().isEmpty() || txtQty.getText().trim().isEmpty() ||
            txtPrice.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Palihug sulati ang tanang fields!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            int qty = Integer.parseInt(txtQty.getText().trim());
            double price = Double.parseDouble(txtPrice.getText().trim());
            if (qty < 0 || price < 0) {
                JOptionPane.showMessageDialog(frame, "Dili pwede negative ang Quantity o Price!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Numero lang ang ibutang sa Quantity ug Price!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private static void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtCategory.setText("");
        txtQty.setText("");
        txtPrice.setText("");
        table.clearSelection();
    }
}
