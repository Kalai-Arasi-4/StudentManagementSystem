import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class StudentManagementSystem extends JFrame implements ActionListener {

    JLabel jtitle;
    JLabel studentName, studentID, studentGrade, dobLabel, genderLabel, contactLabel, emailLabel;
    JTextField jstudentName, jstudentID, jstudentGrade, dobField, contactField, emailField, searchField;
    JRadioButton maleRadio, femaleRadio;
    ButtonGroup genderGroup;
    JButton addStudent, reset, deleteRecord, searchButton;
    JTable studentTable;
    DefaultTableModel tableModel;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/student?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Kalai492005"; // corrected password
    private Connection connection;

    public StudentManagementSystem() {

        setTitle("Student Management System");
        setLayout(null);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jtitle = new JLabel("STUDENT MANAGEMENT SYSTEM");
        jtitle.setBounds(250, 10, 700, 50);
        jtitle.setFont(new Font("Arial", Font.BOLD, 28));

        studentName = new JLabel("Student Name");
        studentName.setBounds(50, 80, 150, 30);

        studentID = new JLabel("Student ID");
        studentID.setBounds(50, 120, 150, 30);

        studentGrade = new JLabel("Grade");
        studentGrade.setBounds(50, 160, 150, 30);

        dobLabel = new JLabel("DOB (dd-MM-yyyy)");
        dobLabel.setBounds(50, 200, 150, 30);

        genderLabel = new JLabel("Gender");
        genderLabel.setBounds(50, 240, 150, 30);

        contactLabel = new JLabel("Contact");
        contactLabel.setBounds(50, 280, 150, 30);

        emailLabel = new JLabel("Email");
        emailLabel.setBounds(50, 320, 150, 30);

        jstudentName = new JTextField();
        jstudentName.setBounds(200, 80, 200, 30);

        jstudentID = new JTextField();
        jstudentID.setBounds(200, 120, 200, 30);

        jstudentGrade = new JTextField();
        jstudentGrade.setBounds(200, 160, 200, 30);

        dobField = new JTextField();
        dobField.setBounds(200, 200, 200, 30);

        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");

        maleRadio.setBounds(200, 240, 80, 30);
        femaleRadio.setBounds(280, 240, 100, 30);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        contactField = new JTextField();
        contactField.setBounds(200, 280, 200, 30);

        emailField = new JTextField();
        emailField.setBounds(200, 320, 200, 30);

        addStudent = new JButton("Add Student");
        addStudent.setBounds(650, 150, 150, 30);

        reset = new JButton("Reset");
        reset.setBounds(650, 200, 150, 30);

        deleteRecord = new JButton("Delete");
        deleteRecord.setBounds(650, 250, 150, 30);

        searchField = new JTextField();
        searchField.setBounds(50, 360, 300, 30);

        searchButton = new JButton("Search");
        searchButton.setBounds(360, 360, 120, 30);

        add(jtitle); add(studentName); add(studentID); add(studentGrade);
        add(dobLabel); add(genderLabel); add(contactLabel); add(emailLabel);
        add(jstudentName); add(jstudentID); add(jstudentGrade);
        add(dobField); add(maleRadio); add(femaleRadio);
        add(contactField); add(emailField);
        add(addStudent); add(reset); add(deleteRecord);
        add(searchField); add(searchButton);

        String[] cols = {"Name", "ID", "Grade", "DOB", "Gender", "Contact", "Email"};
        tableModel = new DefaultTableModel(cols, 0);
        studentTable = new JTable(tableModel);

        JScrollPane sp = new JScrollPane(studentTable);
        sp.setBounds(50, 400, 860, 150);
        add(sp);

        addStudent.addActionListener(this);
        reset.addActionListener(this);
        deleteRecord.addActionListener(this);
        searchButton.addActionListener(this);

        connectDB();
        if (connection == null) {
            JOptionPane.showMessageDialog(this,
                "Unable to connect to the database.\nPlease check your JDBC driver and database settings.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        loadData();

        setVisible(true);
    }

    private void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "DB connection failed: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            connection = null;
        }
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addStudent) {

            String name = jstudentName.getText().trim();
            String id = jstudentID.getText().trim();
            String grade = jstudentGrade.getText().trim();
            String dob = dobField.getText().trim();
            String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";
            String contact = contactField.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty() || id.isEmpty() || grade.isEmpty() || dob.isEmpty() || gender.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields and select gender.");
                return;
            }

            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                sdf.setLenient(false);
                sdf.parse(dob);

                if (connection == null) {
                    JOptionPane.showMessageDialog(this,
                        "No database connection available.",
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String sql = "INSERT INTO students (name, student_id, grade, date_of_birth, gender, contact, email) VALUES (?, ?, ?, STR_TO_DATE(?, '%d-%m-%Y'), ?, ?, ?)";
                PreparedStatement ps = connection.prepareStatement(sql);

                ps.setString(1, name);
                ps.setString(2, id);
                ps.setString(3, grade);
                ps.setString(4, dob);
                ps.setString(5, gender);
                ps.setString(6, contact);
                ps.setString(7, email);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Inserted!");

                tableModel.setRowCount(0); // refresh
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == reset) {
            jstudentName.setText("");
            jstudentID.setText("");
            jstudentGrade.setText("");
            dobField.setText("");
            contactField.setText("");
            emailField.setText("");
            genderGroup.clearSelection();
        }

        if (e.getSource() == deleteRecord) {
            int row = studentTable.getSelectedRow();

            if (row >= 0) {
                String id = tableModel.getValueAt(row, 1).toString();

                try {
                    PreparedStatement ps = connection.prepareStatement(
                        "DELETE FROM students WHERE student_id=?"
                    );
                    ps.setString(1, id);
                    ps.executeUpdate();

                    tableModel.removeRow(row);

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }

        if (e.getSource() == searchButton) {
            String id = searchField.getText();

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 1).equals(id)) {
                    studentTable.setRowSelectionInterval(i, i);
                    break;
                }
            }
        }
    }

    private void loadData() {
        try {
            String sql = "SELECT name, student_id, grade, DATE_FORMAT(date_of_birth, '%d-%m-%Y'), gender, contact, email FROM students";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String[] row = {
                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7)
                };
                tableModel.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}