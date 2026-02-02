// Andrei Lawrence Bael 23-0397-955
// Student Record System - Java Swing Version
// Programmer Identifier included per originality requirement

import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRecordFrame());
    }
}

class StudentRecordFrame extends JFrame {

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField idField, nameField, gradeField;

    public StudentRecordFrame() {
        // Programmer Identifier REQUIRED in JFrame title
        setTitle("Records - Andrei Lawrence Bael 23-0397-955");
        setLayout(new BorderLayout(10, 10));

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Grade"}, 0
        );
        table = new JTable(tableModel);
        table.setRowHeight(24);

        loadCSV();

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        gradeField = new JTextField();

        JButton addButton = new JButton("Add");
        JButton deleteButton = new JButton("Delete");

        inputPanel.add(new JLabel("Student ID"));
        inputPanel.add(new JLabel("Name"));
        inputPanel.add(new JLabel("Grade"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(idField);
        inputPanel.add(nameField);
        inputPanel.add(gradeField);
        inputPanel.add(addButton);

        addButton.addActionListener(e -> addStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(deleteButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addStudent() {
        if (!idField.getText().isEmpty()
                && !nameField.getText().isEmpty()
                && !gradeField.getText().isEmpty()) {

            tableModel.addRow(new Object[]{
                    idField.getText().trim(),
                    nameField.getText().trim(),
                    gradeField.getText().trim()
            });

            idField.setText("");
            nameField.setText("");
            gradeField.setText("");
        }
    }

    private void deleteStudent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            tableModel.removeRow(selectedRow);
        }
    }

    private void loadCSV() {
        try (BufferedReader br =
                     new BufferedReader(new FileReader("class_records.csv"))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    tableModel.addRow(new Object[]{
                            data[0].trim(),
                            data[1].trim(),
                            data[2].trim()
                    });
                }
            }
        } catch (Exception e) {
            System.out.println("CSV Load Error: " + e.getMessage());
        }
    }
}
