import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TableDemo extends JFrame {
    private JTable table1;
    private JPanel panel;
    public TableDemo() {
        this.setContentPane(this.panel);
        this.setTitle("Patient Creator");
        this.setBounds(600, 200, 300, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.populateTable();
    }
    public void populateTable() {
        try {
            String query = "SELECT Appointments.appointment_time, Patients.patient_name, Doctors.doctor_name " +
                    "FROM Appointments " +
                    "JOIN Patients " +
                    "ON Appointments.patient_id = Patients.patient_id " +
                    "JOIN Doctors " +
                    "ON Appointments.doctor_id = Doctors.doctor_id";
            PreparedStatement stm = Database.connection.prepareStatement(query);
            ResultSet result = stm.executeQuery(query);
            table1.setModel(DbUtils.resultSetToTableModel(result));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
