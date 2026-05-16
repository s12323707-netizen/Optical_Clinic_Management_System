 package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReportsFrame extends JFrame {
    // عناصر الواجهة لعرض النتائج
    private JLabel lblTotalPatients, lblTotalRevenue, lblProductCount;
    private JTextArea areaLowStock;
    private JButton btnRefresh, btnBack;

    public ReportsFrame() {
        setTitle("Clinic Management Reports");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. إضافة صورة الخلفية ---
        // تأكدي من وضع الصورة في src/main/resources/reports_bg.jpg
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/main.jpeg"));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // اللوحة الرئيسية (شفافة)
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // --- 2. بناء عناصر عرض الإحصائيات ---
        lblTotalPatients = createReportLabel("Total Patients: Loading...");
        lblTotalRevenue = createReportLabel("Total Revenue: Loading...");
        lblProductCount = createReportLabel("Available Products: Loading...");

        mainPanel.add(lblTotalPatients);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(lblTotalRevenue);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(lblProductCount);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // قسم المنتجات التي أوشكت على النفاد (Business Logic)
        mainPanel.add(new JLabel("Low Stock Alert (Less than 5 pieces):", JLabel.CENTER));
        areaLowStock = new JTextArea(5, 20);
        areaLowStock.setEditable(false);
        mainPanel.add(new JScrollPane(areaLowStock));

        // الأزرار
        btnRefresh = new JButton("Refresh Data");
        btnBack = new JButton("Back");

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(btnRefresh);
        btnPanel.add(btnBack);

        add(mainPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // --- 3. تفعيل الأزرار ---
        btnRefresh.addActionListener(e -> loadStatistics());
        btnBack.addActionListener(e -> this.dispose());

        // تحميل البيانات أول ما تفتح الواجهة
        loadStatistics();
    }

    // ميثود مساعدة لتصميم العناوين
    private JLabel createReportLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(new Color(44, 62, 80));
        return label;
    }

    // --- 4. الـ CRUD (Read) والـ Business Logic ---
    private void loadStatistics() {
        try (Connection conn = org.example.DBConnection.getConnection()) {

            // أ. حساب عدد المرضى (Aggregate Query)
            String sqlPatients = "SELECT COUNT(*) FROM Patient";
            Statement stmtP = conn.createStatement();
            ResultSet rsP = stmtP.executeQuery(sqlPatients);
            if (rsP.next()) lblTotalPatients.setText("Total Patients Registered: " + rsP.getInt(1));

            // ب. حساب إجمالي الدخل (Business Logic: Summing revenue)
            String sqlRevenue = "SELECT SUM(Total) FROM Invoice WHERE PaymentStatus = 'Paid'";
            Statement stmtR = conn.createStatement();
            ResultSet rsR = stmtR.executeQuery(sqlRevenue);
            if (rsR.next()) lblTotalRevenue.setText("Total Clinic Revenue: $" + rsR.getDouble(1));

            // ج. التنبيه بنقص المخزن (Business Logic: Alert Logic)
            String sqlStock = "SELECT ProductName, StockQuantity FROM Product WHERE StockQuantity < 5";
            Statement stmtS = conn.createStatement();
            ResultSet rsS = stmtS.executeQuery(sqlStock);
            StringBuilder sb = new StringBuilder();
            while (rsS.next()) {
                sb.append("- ").append(rsS.getString("ProductName"))
                        .append(" (Only ").append(rsS.getInt("StockQuantity")).append(" left!)\n");
            }
            areaLowStock.setText(sb.toString());

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ReportsFrame().setVisible(true);
    }
}