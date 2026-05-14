import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PatientPanel extends JPanel {

    private DefaultTableModel patientModel;
    private JTable patientTable;

    public PatientPanel() {

        setLayout(new BorderLayout());

        // Table
        String[] columns = {"ID", "Name", "Gender", "Contact"};

        patientModel = new DefaultTableModel(columns, 0);
        patientTable = new JTable(patientModel);

        JScrollPane scrollPane = new JScrollPane(patientTable);

        // Form
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField contactField = new JTextField();

        JButton addBtn = new JButton("Add Patient");
        JButton deleteBtn = new JButton("Delete");

        form.add(new JLabel("Patient ID"));
        form.add(idField);

        form.add(new JLabel("Name"));
        form.add(nameField);

        form.add(new JLabel("Gender"));
        form.add(genderField);

        form.add(new JLabel("Contact"));
        form.add(contactField);

        form.add(addBtn);
        form.add(deleteBtn);

        // Add Button
        addBtn.addActionListener(e -> {

            patientModel.addRow(new Object[]{
                    idField.getText(),
                    nameField.getText(),
                    genderField.getText(),
                    contactField.getText()
            });

            idField.setText("");
            nameField.setText("");
            genderField.setText("");
            contactField.setText("");
        });

        // Delete Button
        deleteBtn.addActionListener(e -> {

            int row = patientTable.getSelectedRow();

            if (row != -1) {
                patientModel.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Select a row first!");
            }
        });

        add(scrollPane, BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }
}