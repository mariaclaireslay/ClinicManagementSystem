import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AppointmentPanel extends JPanel {

    private DefaultTableModel appointmentModel;
    private JTable appointmentTable;

    public AppointmentPanel() {

        setLayout(new BorderLayout());

        String[] columns = {"Patient", "Doctor", "Date", "Status"};

        appointmentModel = new DefaultTableModel(columns, 0);
        appointmentTable = new JTable(appointmentModel);

        JScrollPane scrollPane = new JScrollPane(appointmentTable);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        JTextField patientField = new JTextField();
        JTextField doctorField = new JTextField();
        JTextField dateField = new JTextField();

        String[] statusOptions = {
                "Scheduled",
                "Completed",
                "Cancelled"
        };

        JComboBox<String> statusBox =
                new JComboBox<>(statusOptions);

        JButton addBtn = new JButton("Add Appointment");

        form.add(new JLabel("Patient"));
        form.add(patientField);

        form.add(new JLabel("Doctor"));
        form.add(doctorField);

        form.add(new JLabel("Date"));
        form.add(dateField);

        form.add(new JLabel("Status"));
        form.add(statusBox);

        form.add(addBtn);

        // Add Button
        addBtn.addActionListener(e -> {

            appointmentModel.addRow(new Object[]{
                    patientField.getText(),
                    doctorField.getText(),
                    dateField.getText(),
                    statusBox.getSelectedItem()
            });

            patientField.setText("");
            doctorField.setText("");
            dateField.setText("");
        });

        add(scrollPane, BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }
}