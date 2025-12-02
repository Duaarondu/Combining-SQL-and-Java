import javax.swing.*;
import java.awt.event.*;
import java.sql.SQLException;

public class MainMenu extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JPanel panel;
    private JButton patientCreatorButton;
    private JButton tableDemoButton;
    private JButton comboBoxDemoButton;

    public MainMenu() {
        this.setContentPane(contentPane);
        this.setTitle("Main Menu");
        this.setBounds(600, 200, 300, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setUpPatientCreatorButtonAction();
        setUpTableDemoButtonAction();
        setUpComboBoxDemoButtonAction();
    }


        public void setUpPatientCreatorButtonAction() {
            patientCreatorButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    goToPatientCreator();
                }
            });
        }

        public void setUpTableDemoButtonAction() {
            tableDemoButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    goToTableDemo();
                }
            });
        }

        public void setUpComboBoxDemoButtonAction() {
            comboBoxDemoButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    goToComboBoxDemo();
                }
            });
        }

        public void goToPatientCreator() {
            this.dispose();
            new PatientCreator();
        }

        public void goToTableDemo() {
            this.dispose();
            new TableDemo();
        }

        public void goToComboBoxDemo() {
            this.dispose();
            new ComboBoxDemo();
    }

    public static void main(String[] args) {
        Database.connect();
        setupClosingDBConnection();
        new MainMenu();

    }

    public static void setupClosingDBConnection() {
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
            public void run() {
                try {
                    Database.connection.close();
                    System.out.println("Application Closed - DB Connection Closed");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }, "Shutdown-thread"));
    }
}
