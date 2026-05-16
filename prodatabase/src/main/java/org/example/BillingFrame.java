 package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class BillingFrame extends JFrame {
    // تعريف العناصر (UI Components)
    private JTextField txtOrderID, txtAmount, txtDiscount, txtTotal, txtAmountPaid;
    private JComboBox<String> cmbPaymentMethod;
    private JButton btnCalculate, btnSaveInvoice, btnBack;

    public BillingFrame() {
        setTitle("Billing & Payment Management");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. إضافة صورة الخلفية (Background Image) ---
        // تأكدي من وضع الصورة في src/main/resources/billing_bg.jpg
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/main.jpeg"));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // إنشاء لوحة الإدخال (Main Panel)
        JPanel mainPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        mainPanel.setOpaque(false); // لجعلها شفافة تظهر الخلفية
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        // --- 2. بناء عناصر الواجهة (Fields) ---
        mainPanel.add(new JLabel("Order ID (Reference):"));
        txtOrderID = new JTextField();
        mainPanel.add(txtOrderID);

        mainPanel.add(new JLabel("Base Amount ($):"));
        txtAmount = new JTextField();
        mainPanel.add(txtAmount);

        mainPanel.add(new JLabel("Discount ($):"));
        txtDiscount = new JTextField("0"); // قيمة افتراضية
        mainPanel.add(txtDiscount);

        mainPanel.add(new JLabel("Net Total ($):"));
        txtTotal = new JTextField();
        txtTotal.setEditable(false); // ممنوع التعديل عليه يدوياً (Logic)
        txtTotal.setBackground(Color.LIGHT_GRAY);
        mainPanel.add(txtTotal);

        mainPanel.add(new JLabel("Amount Paid Now ($):"));
        txtAmountPaid = new JTextField();
        mainPanel.add(txtAmountPaid);

        mainPanel.add(new JLabel("Payment Method:"));
        String[] methods = {"Cash", "Visa/MasterCard", "Insurance"};
        cmbPaymentMethod = new JComboBox<>(methods);
        mainPanel.add(cmbCategory(cmbPaymentMethod)); // ميثود مساعدة للتنسيق

        // أزرار العمليات
        btnCalculate = new JButton("Calculate Total");
        btnSaveInvoice = new JButton("Generate Invoice & Pay");
        btnSaveInvoice.setBackground(new Color(39, 174, 96)); // أخضر للنجاح
        btnSaveInvoice.setForeground(Color.WHITE);

        btnBack = new JButton("Back");

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnCalculate);
        buttonPanel.add(btnSaveInvoice);
        buttonPanel.add(btnBack);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- 3. تفعيل الأزرار (Events) ---

        // زر الحساب (Logic)
        btnCalculate.addActionListener(e -> calculateNetTotal());

        // زر الحفظ (CRUD)
        btnSaveInvoice.addActionListener(e -> processPayment());

        btnBack.addActionListener(e -> this.dispose());
    }

    // --- 4. الـ Business Logic (منطق الحسابات) ---
    private void calculateNetTotal() {
        try {
            double amount = Double.parseDouble(txtAmount.getText());
            double discount = Double.parseDouble(txtDiscount.getText());

            // القانون: المجموع يساوي المبلغ ناقص الخصم
            double total = amount - discount;

            if (total < 0) {
                JOptionPane.showMessageDialog(this, "Discount cannot be more than the amount!");
                return;
            }
            txtTotal.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    // --- 5. الـ CRUD & Database Logic ---
    private void processPayment() {
        // تأكدي من الضغط على زر Calculate أولاً
        if (txtTotal.getText().isEmpty()) {
            calculateNetTotal();
        }

        try (Connection conn = org.example.DBConnection.getConnection()) {
            conn.setAutoCommit(false); // نبدأ Transaction لضمان حفظ الفاتورة والدفع معاً

            // أ. إضافة الفاتورة (Create Invoice)
            String sqlInvoice = "INSERT INTO Invoice (OrderID, Amount, Discount, Total, PaymentStatus) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmtInv = conn.prepareStatement(sqlInvoice, Statement.RETURN_GENERATED_KEYS);
            pstmtInv.setInt(1, Integer.parseInt(txtOrderID.getText()));
            pstmtInv.setDouble(2, Double.parseDouble(txtAmount.getText()));
            pstmtInv.setDouble(3, Double.parseDouble(txtDiscount.getText()));
            pstmtInv.setDouble(4, Double.parseDouble(txtTotal.getText()));

            // Logic: إذا دفع كامل المبلغ يكون الحالة Paid وإلا Partial
            double paid = Double.parseDouble(txtAmountPaid.getText());
            double total = Double.parseDouble(txtTotal.getText());
            String status = (paid >= total) ? "Paid" : "Partial";
            pstmtInv.setString(5, status);
            pstmtInv.executeUpdate();

            // ب. إضافة عملية الدفع (Create Payment)
            ResultSet rs = pstmtInv.getGeneratedKeys();
            if (rs.next()) {
                int invoiceId = rs.getInt(1);
                String sqlPay = "INSERT INTO Payment (InvoiceID, PaymentDate, AmountPaid, PaymentMethod) VALUES (?, ?, ?, ?)";
                PreparedStatement pstmtPay = conn.prepareStatement(sqlPay);
                pstmtPay.setInt(1, invoiceId);
                pstmtPay.setDate(2, Date.valueOf(LocalDate.now())); // تاريخ اليوم
                pstmtPay.setDouble(3, paid);
                pstmtPay.setString(4, cmbPaymentMethod.getSelectedItem().toString());
                pstmtPay.executeUpdate();
            }

            conn.commit(); // تنفيذ كل العمليات في الداتابيس
            JOptionPane.showMessageDialog(this, "Invoice Generated and Payment Recorded!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error in Processing: " + e.getMessage());
        }
    }

    // ميثود مساعدة لتنسيق الكومبوبوكس
    private JComponent cmbCategory(JComponent c) { return c; }

    public static void main(String[] args) {
        new BillingFrame().setVisible(true);
    }
}