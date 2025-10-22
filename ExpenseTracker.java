import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

class Expense {
    double amount;
    String category;
    String description;
    LocalDate date;

    public Expense(double amount, String category, String description) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = LocalDate.now();
    }
}

public class ExpenseTracker extends JFrame {
    private ArrayList<Expense> expenses = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel totalLabel; // Label to show total expense

    public ExpenseTracker() {
        setTitle("Expense Tracker 💰");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("Expense Tracker", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setOpaque(true);
        header.setBackground(new Color(52, 152, 219));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // Table
        String[] columns = {"Date", "Category", "Description", "Amount"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setRowHeight(25);
        table.setBackground(new Color(236, 240, 241));
        table.setForeground(Color.BLACK);
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Input Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField categoryField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField amountField = new JTextField();

        JButton addButton = new JButton("Add Expense");
        addButton.setBackground(new Color(39, 174, 96));
        addButton.setForeground(Color.WHITE);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setBackground(new Color(192, 57, 43));
        deleteButton.setForeground(Color.WHITE);

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(addButton);
        inputPanel.add(deleteButton);

        add(inputPanel, BorderLayout.SOUTH);

        // Total Panel
        JPanel totalPanel = new JPanel();
        totalPanel.setBackground(new Color(149, 165, 166));
        totalLabel = new JLabel("Total Expense: 0.0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(Color.WHITE);
        totalPanel.add(totalLabel);
        add(totalPanel, BorderLayout.NORTH); // add below header

        // Button Actions
        addButton.addActionListener(e -> {
            try {
                String category = categoryField.getText();
                String description = descriptionField.getText();
                double amount = Double.parseDouble(amountField.getText());

                Expense exp = new Expense(amount, category, description);
                expenses.add(exp);
                tableModel.addRow(new Object[]{exp.date, exp.category, exp.description, exp.amount});
                updateTotal();

                // Clear fields
                categoryField.setText("");
                descriptionField.setText("");
                amountField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                expenses.remove(selectedRow);
                tableModel.removeRow(selectedRow);
                updateTotal();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        setVisible(true);
    }

    private void updateTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        totalLabel.setText("Total Expense: " + total);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTracker());
    }
}
