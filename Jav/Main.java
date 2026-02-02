// Andrei Lawrence Bael | 23-0397-955
// Student Record System - Java Swing Version
// Programmer Identifier included per originality requirement

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentRecordFrame::new);
    }
}

class StudentRecordFrame extends JFrame {

    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField idField, firstNameField, lastNameField;
    private JTextField lab1Field, lab2Field, lab3Field;
    private JTextField prelimField, attendanceField;

    public StudentRecordFrame() {

        setTitle("Records - Andrei Lawrence Bael 23-0397-955");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // TABLE
        tableModel = new DefaultTableModel(new String[]{
                "Student ID",
                "First Name",
                "Last Name",
                "Lab Work 1",
                "Lab Work 2",
                "Lab Work 3",
                "Prelim Exam",
                "Attendance Grade"
        }, 0);

        table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        idField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        lab1Field = new JTextField();
        lab2Field = new JTextField();
        lab3Field = new JTextField();
        prelimField = new JTextField();
        attendanceField = new JTextField();

        inputPanel.add(new JLabel("Student ID"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("First Name"));
        inputPanel.add(firstNameField);

        inputPanel.add(new JLabel("Last Name"));
        inputPanel.add(lastNameField);
        inputPanel.add(new JLabel("Lab Work 1"));
        inputPanel.add(lab1Field);

        inputPanel.add(new JLabel("Lab Work 2"));
        inputPanel.add(lab2Field);
        inputPanel.add(new JLabel("Lab Work 3"));
        inputPanel.add(lab3Field);

        inputPanel.add(new JLabel("Prelim Exam"));
        inputPanel.add(prelimField);
        inputPanel.add(new JLabel("Attendance Grade"));
        inputPanel.add(attendanceField);

        add(inputPanel, BorderLayout.NORTH);

        // BUTTONS
        JButton addButton = new JButton("Add");
        JButton deleteButton = new JButton("Delete");

        addButton.addActionListener(e -> addStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // LOAD MOCK DATA
        loadMockData();

        setVisible(true);
    }

    private void addStudent() {
        if (idField.getText().isEmpty()
                || firstNameField.getText().isEmpty()
                || lastNameField.getText().isEmpty()
                || lab1Field.getText().isEmpty()
                || lab2Field.getText().isEmpty()
                || lab3Field.getText().isEmpty()
                || prelimField.getText().isEmpty()
                || attendanceField.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        tableModel.addRow(new Object[]{
                idField.getText().trim(),
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                lab1Field.getText().trim(),
                lab2Field.getText().trim(),
                lab3Field.getText().trim(),
                prelimField.getText().trim(),
                attendanceField.getText().trim()
        });

        clearFields();
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            tableModel.removeRow(row);
        }
    }

    private void clearFields() {
        idField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        lab1Field.setText("");
        lab2Field.setText("");
        lab3Field.setText("");
        prelimField.setText("");
        attendanceField.setText("");
    }

    // MOCK DATA AUTO-LOADED ON START
    private void loadMockData() {
        tableModel.addRow(new Object[]{
                "23-0397-955", "Andrei", "Bael", "95", "92", "94", "93", "100"
        });
        tableModel.addRow(new Object[]{
                "23-0412-101", "Maria", "Santos", "88", "90", "87", "89", "98"
        });
        tableModel.addRow(new Object[]{
                "23-0388-222", "John", "Reyes", "85", "82", "80", "84", "95"
        });
    }
}
