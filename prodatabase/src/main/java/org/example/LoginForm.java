package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame {
    // تعريف العناصر
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginForm() {
        // إعدادات النافذة الأساسية
        setTitle("Login - Optical Clinic System");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. إضافة صورة الخلفية (مع معالجة الأخطاء)
        java.net.URL imgURL = getClass().getResource("/login.jpeg");
        if (imgURL != null) {
            ImageIcon bgIcon = new ImageIcon(imgURL);
            JLabel lblBackground = new JLabel(bgIcon);
            lblBackground.setLayout(new BorderLayout());
            this.setContentPane(lblBackground);
        } else {
            System.err.println("Warning: login.jpeg not found in resources folder.");
            this.getContentPane().setBackground(Color.LIGHT_GRAY);
        }

        // 2. إنشاء لوحة العناصر (Panel) لتكون فوق الخلفية
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false); // مهم جداً لتظهر الخلفية من تحتها
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // اسم المستخدم
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblUser = new JLabel("Username:");
        lblUser.setForeground(Color.BLACK); // غيري اللون ليتناسب مع صورتك
        mainPanel.add(lblUser, gbc);

        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        mainPanel.add(txtUsername, gbc);

        // كلمة المرور
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setForeground(Color.BLACK);
        mainPanel.add(lblPass, gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        mainPanel.add(txtPassword, gbc);

        // زر الدخول
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(41, 128, 185));
        btnLogin.setForeground(Color.WHITE);
        mainPanel.add(btnLogin, gbc);

        // إضافة اللوحة الرئيسية للواجهة
        add(mainPanel, BorderLayout.CENTER);

        // 3. برمجة الأزرار
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        // Business Logic: التحقق (تقدري تربطيه بالداتابيس لاحقاً)
        if (user.equals("admin") && pass.equals("12345")) {
            JOptionPane.showMessageDialog(this, "Welcome Back!");

            // فتح الواجهة الرئيسية وإغلاق اللوجن
            // تأكدي من وجود كلاس اسمه MainDashboard في مشروعك
            new MainDashboard().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error: Wrong username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // تشغيل الواجهة
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}