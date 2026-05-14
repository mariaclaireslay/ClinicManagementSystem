import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PrescriptionPanel extends JPanel {

    private DefaultTableModel prescriptionModel;
    private JTable prescriptionTable;

    public PrescriptionPanel() {

        setLayout(new BorderLayout());

        String[] columns = {"Patient", "Medicine", "Dosage"};

        prescriptionModel = new DefaultTableModel(columns, 0);
        prescriptionTable = new JTable(prescriptionModel);

        JScrollPane scrollPane = new JScrollPane(prescriptionTable);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField patientField = new JTextField();
        JTextField medicineField = new JTextField();
        JTextField dosageField = new JTextField();

        JButton addBtn = new JButton("Add Prescription");

        form.add(new JLabel("Patient"));
        form.add(patientField);

        form.add(new JLabel("Medicine"));
        form.add(medicineField);

        form.add(new JLabel("Dosage"));
        form.add(dosageField);

        form.add(addBtn);

        // Add Button
        addBtn.addActionListener(e -> {

            prescriptionModel.addRow(new Object[]{
                    patientField.getText(),
                    medicineField.getText(),
                    dosageField.getText()
            });

            patientField.setText("");
            medicineField.setText("");
            dosageField.setText("");
        });

        add(scrollPane, BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }
}