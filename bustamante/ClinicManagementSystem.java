import javax.swing.*;

public class ClinicManagementSystem extends JFrame {

    public ClinicManagementSystem() {

        setTitle("Clinic Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tabs
        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Patients", new PatientPanel());
        tabs.add("Appointments", new AppointmentPanel());
        tabs.add("Prescriptions", new PrescriptionPanel());

        add(tabs);

        setVisible(true);
    }
}