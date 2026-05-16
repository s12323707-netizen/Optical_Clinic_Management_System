package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ProductManagementFrame extends JFrame {
    // تعريف العناصر (Components)
    private JTextField txtID, txtName, txtPrice, txtStock;
    private JComboBox<String> cmbCategory;
    private JButton btnAdd, btnUpdate, btnDelete, btnBack;

    public ProductManagementFrame() {
        setTitle("Optical Shop & Inventory Management");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. إضافة صورة الخلفية (Background) ---
        // تأكدي من وضع الصورة في src/main/resources/shop_bg.jpg
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/main.jpeg"));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // لوحة الإدخال (Main Form Panel)
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setOpaque(false); // شفافة عشان تظهر الخلفية
        formPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        // --- 2. بناء عناصر الواجهة (UI) ---
        formPanel.add(new JLabel("Product ID (For Update/Delete):"));
        txtID = new JTextField();
        formPanel.add(txtID);

        formPanel.add(new JLabel("Product Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Category:"));
        String[] categories = {"Frames", "Lenses", "Sunglasses", "Contact Lenses"};
        cmbCategory = new JComboBox<>(categories);
        formPanel.add(cmbCategory);

        formPanel.add(new JLabel("Price ($):"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("Stock Quantity:"));
        txtStock = new JTextField();
        formPanel.add(txtStock);

        // أزرار العمليات (CRUD Buttons)
        btnAdd = new JButton("Add Product");
        btnUpdate = new JButton("Update Price/Stock");
        btnDelete = new JButton("Delete Product");
        btnBack = new JButton("Back");

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnAdd); buttonPanel.add(btnUpdate); buttonPanel.add(btnDelete); buttonPanel.add(btnBack);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- 3. تفعيل الأزرار وربطها بالمنطق ---
        btnAdd.addActionListener(e -> addProduct());
        btnUpdate.addActionListener(e -> updateProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnBack.addActionListener(e -> this.dispose());
    }

    // --- 4. منطق الـ CRUD والـ Business Logic ---

    // أ. الإضافة (CREATE) مع Business Logic
    private void addProduct() {
        // Business Logic: التأكد من أن السعر والكمية مش "سالب"
        try {
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());

            if (price <= 0 || stock < 0) {
                JOptionPane.showMessageDialog(this, "Price must be > 0 and Stock >= 0");
                return; // وقف العملية
            }

            String sql = "INSERT INTO Product (ProductName, Category, Price, StockQuantity) VALUES (?, ?, ?, ?)";
            executeSQL(sql, txtName.getText(), cmbCategory.getSelectedItem().toString(), price, stock);
            JOptionPane.showMessageDialog(this, "Product Added!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for Price and Stock");
        }
    }

    // ب. التعديل (UPDATE)
    private void updateProduct() {
        String sql = "UPDATE Product SET Price = ?, StockQuantity = ? WHERE ProductID = ?";
        try {
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());
            int id = Integer.parseInt(txtID.getText());

            executeSQL(sql, price, stock, id);
            JOptionPane.showMessageDialog(this, "Product Updated!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating: " + e.getMessage());
        }
    }

    // ج. الحذف (DELETE)
    private void deleteProduct() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?");
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM Product WHERE ProductID = ?";
            try {
                executeSQL(sql, Integer.parseInt(txtID.getText()));
                JOptionPane.showMessageDialog(this, "Product Deleted!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error deleting.");
            }
        }
    }

    // ميثود مساعدة لتنفيذ أوامر SQL (Database Connection)
    private void executeSQL(String sql, Object... params) {
        try (Connection conn = org.example.DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ProductManagementFrame().setVisible(true);
    }
}