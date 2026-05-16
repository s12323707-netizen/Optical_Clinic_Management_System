
package org.example;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PrescriptionFrame extends JFrame {
    // تعريف الحقول بناءً على أعمدة جدول Prescription في SQL
    private JTextField txtTestID, txtRSphere, txtRCylinder, txtRAxis;
    private JTextField txtLSphere, txtLCylinder, txtLAxis;
    private JTextArea txtNotes;
    private JButton btnSave, btnBack;

    public PrescriptionFrame() {
        setTitle("Optical Prescription Entry");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- إضافة الخلفية (Background) ---
        // ملاحظة: تأكدي من وضع الصورة في مجلد resources
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/main.jpeg"));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // اللوحة الرئيسية مع جعلها شفافة
        JPanel mainPanel = new JPanel(new GridLayout(9, 2, 10, 10));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // --- إضافة الحقول (Fields) ---
        mainPanel.add(new JLabel("Connect to Test ID:")); // لربط الوصفة برقم الفحص
        txtTestID = new JTextField();
        mainPanel.add(txtTestID);

        // بيانات العين اليمنى (Right Eye)
        mainPanel.add(new JLabel("Right Sphere (SPH):"));
        txtRSphere = new JTextField();
        mainPanel.add(txtRSphere);

        mainPanel.add(new JLabel("Right Cylinder (CYL):"));
        txtRCylinder = new JTextField();
        mainPanel.add(txtRCylinder);

        mainPanel.add(new JLabel("Right Axis:"));
        txtRAxis = new JTextField();
        mainPanel.add(txtRAxis);

        // بيانات العين اليسرى (Left Eye)
        mainPanel.add(new JLabel("Left Sphere (SPH):"));
        txtLSphere = new JTextField();
        mainPanel.add(txtLSphere);

        mainPanel.add(new JLabel("Left Cylinder (CYL):"));
        txtLCylinder = new JTextField();
        mainPanel.add(txtLCylinder);

        mainPanel.add(new JLabel("Left Axis:"));
        txtLAxis = new JTextField();
        mainPanel.add(txtLAxis);

        mainPanel.add(new JLabel("Additional Notes:"));
        txtNotes = new JTextArea(3, 20);
        mainPanel.add(new JScrollPane(txtNotes));

        // الأزرار
        btnBack = new JButton("Back");
        btnSave = new JButton("Save Prescription");
        btnSave.setBackground(new Color(52, 152, 219)); // لون أزرق مميز
        btnSave.setForeground(Color.WHITE);

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnBack);
        buttonPanel.add(btnSave);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- تفعيل الأزرار ---
        btnSave.addActionListener(e -> savePrescription());
        btnBack.addActionListener(e -> this.dispose());
    }

    // ميثود الربط مع قاعدة البيانات
    private void savePrescription() {
        // جملة الـ SQL مطابقة تماماً لأسماء الجداول عندك
        String sql = "INSERT INTO Prescription (TestID, RightSphere, RightCylinder, RightAxis, LeftSphere, LeftCylinder, LeftAxis, Notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // تحويل النصوص من الواجهة إلى قيم رقمية للـ SQL
            pstmt.setInt(1, Integer.parseInt(txtTestID.getText()));
            pstmt.setDouble(2, Double.parseDouble(txtRSphere.getText()));
            pstmt.setDouble(3, Double.parseDouble(txtRCylinder.getText()));
            pstmt.setInt(4, Integer.parseInt(txtRAxis.getText()));
            pstmt.setDouble(5, Double.parseDouble(txtLSphere.getText()));
            pstmt.setDouble(6, Double.parseDouble(txtLCylinder.getText()));
            pstmt.setInt(7, Integer.parseInt(txtLAxis.getText()));
            pstmt.setString(8, txtNotes.getText());

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Prescription saved successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Check your inputs. " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new PrescriptionFrame().setVisible(true);
    }
}