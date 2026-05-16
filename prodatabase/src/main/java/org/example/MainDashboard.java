 package org.example;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    private JButton btnExam, btnPrescription, btnInventory, btnBilling, btnReports, btnLogout;

    public MainDashboard() {
        setTitle("Optical Clinic Management System - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. إضافة صورة الخلفية (Background) ---
        // يفضل اختيار صورة واسعة لعيادة أو مكتب استقبال
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/main.jpeg"));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // لوحة العنوان
        JLabel lblWelcome = new JLabel("Welcome to Optical Clinic System", JLabel.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 28));
        lblWelcome.setForeground(new Color(41, 128, 185));
        lblWelcome.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        add(lblWelcome, BorderLayout.NORTH);

        // --- 2. شبكة الأزرار (Buttons Grid) ---
        JPanel menuPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        menuPanel.setOpaque(false); // شفافة لإظهار الخلفية
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        // تعريف الأزرار الـ 5 + زر الخروج
        btnExam = createMenuButton("Eye Examination", "/resources/exam_icon.png");
        btnPrescription = createMenuButton("Prescriptions", "/resources/presc_icon.png");
        btnInventory = createMenuButton("Store & Inventory", "/resources/store_icon.png");
        btnBilling = createMenuButton("Billing & Payments", "/resources/pay_icon.png");
        btnReports = createMenuButton("Clinic Reports", "/resources/report_icon.png");
        btnLogout = createMenuButton("Logout", "/resources/logout_icon.png");

        menuPanel.add(btnExam);
        menuPanel.add(btnPrescription);
        menuPanel.add(btnInventory);
        menuPanel.add(btnBilling);
        menuPanel.add(btnReports);
        menuPanel.add(btnLogout);

        add(menuPanel, BorderLayout.CENTER);

        // --- 3. برمجة التنقل (Navigation Logic) ---

        btnExam.addActionListener(e -> new EyeExaminationFrame().setVisible(true));
        btnPrescription.addActionListener(e -> new PrescriptionFrame().setVisible(true));
        btnInventory.addActionListener(e -> new ProductManagementFrame().setVisible(true));
        btnBilling.addActionListener(e -> new BillingFrame().setVisible(true));
        btnReports.addActionListener(e -> new ReportsFrame().setVisible(true));

        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            this.dispose();
        });
    }

    // ميثود مساعدة لتصميم الأزرار بشكل موحد وجذاب
    private JButton createMenuButton(String text, String iconPath) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setBackground(new Color(245, 245, 245));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // يمكنك إضافة أيقونات للأزرار إذا توفرت لديكِ
        // button.setIcon(new ImageIcon(getClass().getResource(iconPath)));
        return button;
    }

    public static void main(String[] args) {
        new MainDashboard().setVisible(true);
    }
}