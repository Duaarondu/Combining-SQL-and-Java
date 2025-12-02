import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ComboBoxDemo extends JFrame {
    private JPanel panel;
    private JComboBox comboBox1;
    private DefaultComboBoxModel patientsCBModel;

    public ComboBoxDemo() {
        this.setContentPane(this.panel);
        this.setTitle("ComboBox Demo");
        this.setBounds(600, 200, 300, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.populateComboBox();
    }

    public void populateComboBox() {
        try {
            String query = "SELECT * FROM Patients"; // Enter the query
            PreparedStatement stm = Database.connection.prepareStatement(query); // Create statement

            patientsCBModel = new DefaultComboBoxModel<>(); // Reset the Model

            ResultSet result = stm.executeQuery(); // Execute the query
            while (result.next()) {
                String patientName = result.getString("patient_name");
                patientsCBModel.addElement(patientName);
            }

            this.comboBox1.setModel(patientsCBModel);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
