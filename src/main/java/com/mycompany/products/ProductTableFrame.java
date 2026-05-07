/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.products;

import com.mycompany.products.ProductModel;
import  com.mycompany.products.ProductService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductTableFrame extends JFrame {

    // TABLE
    private JTable table;
    private DefaultTableModel tableModel;

    // BUTTONS
    private JButton btnLoad;
    private JButton btnRefresh;
    private JButton btnDelete;

    // SERVICE
    private ProductService productService;

    public ProductTableFrame() {

        productService = new ProductService();

        // FRAME SETTINGS
        setTitle("Products Table");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // PANEL
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // HEADING
        JLabel heading = new JLabel(
                "PRODUCTS TABLE",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(heading, BorderLayout.NORTH);

        // TABLE MODEL
        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Price");
        tableModel.addColumn("Featured");
        tableModel.addColumn("Company");

        // TABLE
        table = new JTable(tableModel);

        JScrollPane scrollPane =
                new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        btnLoad = new JButton("Load Products");
        btnRefresh = new JButton("Refresh");
        btnDelete = new JButton("Delete Selected");

        buttonPanel.add(btnLoad);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnDelete);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        // ADD PANEL
        add(panel);

        // BUTTON EVENTS
        loadProducts();
        refreshProducts();
        deleteProduct();

        // AUTO LOAD DATA
        fetchProducts();
    }

    // FETCH PRODUCTS FROM API
    private void fetchProducts() {
        try {
            // CLEAR TABLE
            tableModel.setRowCount(0);
            // GET PRODUCTS
            List<ProductModel> products = productService.getProducts();
            // ADD ROWS
            for (ProductModel product : products) {
                Object[] row = {
                        product.get_id(),
                        product.getName(),
                        product.getPrice(),
                        product.isFeatured(),
                        product.getCompany()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Error Loading Products: "
                            + e.getMessage()
            );
        }
    }

    // LOAD BUTTON
    private void loadProducts() {
        btnLoad.addActionListener(e -> {
            fetchProducts();
        });
    }

    // REFRESH BUTTON
    private void refreshProducts() {

        btnRefresh.addActionListener(e -> {
            fetchProducts();
        });
    }

    // DELETE PRODUCT
    private void deleteProduct() {
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog( null, "Please Select A Product");
                return;
            }

            // GET ID FROM TABLE
            String id = tableModel.getValueAt(  selectedRow, 0).toString();

            // CONFIRM DELETE
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Delete Selected Product?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                boolean success = productService.deleteProduct(id);

                if (success) {
                    JOptionPane.showMessageDialog(    null,   "Product Deleted Successfully"  );
                    // REFRESH TABLE
                    fetchProducts();
                } else {
                    JOptionPane.showMessageDialog(  null,    "Failed To Delete Product"  );
                }
            }
        });
    }
}