package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EyeExaminationFrame extends JFrame {
    private JTextField txtPatientID, txtEmployeeID;
    private JTextArea txtRightEye, txtLeftEye, txtDiagnosis, txtNotes;
    private JButton btnSave, btnBack;

    public EyeExaminationFrame() {
        setTitle("Eye Examination Desk");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- إضافة صورة الخلفية (Question 1) ---
        // تأكدي من وجود الصورة في مجلد resources باسم examination_bg.jpg
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/main.jpeg"));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // Main Panel (شفاف ليظهر ما خلفه)
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- عناصر الإدخال ---
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Patient ID:"), gbc);
        txtPatientID = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(txtPatientID, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Doctor ID:"), gbc);
        txtEmployeeID = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(txtEmployeeID, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Right Eye Result:"), gbc);
        txtRightEye = new JTextArea(3, 15);
        gbc.gridx = 1;
        mainPanel.add(new JScrollPane(txtRightEye), gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Left Eye Result:"), gbc);
        txtLeftEye = new JTextArea(3, 15);
        gbc.gridx = 1;
        mainPanel.add(new JScrollPane(txtLeftEye), gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Diagnosis:"), gbc);
        txtDiagnosis = new JTextArea(3, 15);
        gbc.gridx = 1;
        mainPanel.add(new JScrollPane(txtDiagnosis), gbc);

        // أزرار التحكم
        btnSave = new JButton("Save Examination");
        btnSave.setBackground(new Color(46, 204, 113));
        btnSave.setForeground(Color.WHITE);

        btnBack = new JButton("Back to Dashboard");

        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(btnBack, gbc);
        gbc.gridx = 1;
        mainPanel.add(btnSave, gbc);

        add(mainPanel);

        // --- برمجة الأزرار (Question 3) ---
        btnSave.addActionListener(e -> saveExaminationData());
        btnBack.addActionListener(e -> {
            // new Dashboard().setVisible(true);
            this.dispose();
        });
    }

    // ميثود الربط مع قاعدة البيانات (Question 2 & 3)
    private void saveExaminationData() {
        String query = "INSERT INTO EyeTest (PatientID, EmployeeID, Date, RightEyeResult, LeftEyeResult, Diagnosis) VALUES (?, ?, CURDATE(), ?, ?, ?)";

        try (Connection conn = org.example.DBConnection.getConnection(); // استخدام كلاس الربط الذي أنشأتيه
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, Integer.parseInt(txtPatientID.getText()));
            pstmt.setInt(2, Integer.parseInt(txtEmployeeID.getText()));
            pstmt.setString(3, txtRightEye.getText());
            pstmt.setString(4, txtLeftEye.getText());
            pstmt.setString(5, txtDiagnosis.getText());

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Examination Data Saved Successfully!");

        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new EyeExaminationFrame().setVisible(true);
    }
}