/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.products;

import com.mycompany.products.ProductModel;
import com.mycompany.products.ProductService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductForm extends JFrame {

    // FORM COMPONENTS
    private JTextField txtName;
    private JTextField txtPrice;
    private JTextField txtCompany;

    private JCheckBox chkFeatured;

    private JButton btnSave;
    private JButton btnClear;

    // SERVICE
    private ProductService productService;

    public ProductForm() {

        productService = new ProductService();

        // FRAME SETTINGS
        setTitle("Product Form");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // MAIN PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // HEADING
        JLabel lblHeading = new JLabel("PRODUCT FORM");
        lblHeading.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeading.setBounds(110, 20, 250, 30);
        panel.add(lblHeading);

        // NAME
        JLabel lblName = new JLabel("Product Name:");
        lblName.setBounds(30, 80, 120, 25);
        panel.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(150, 80, 180, 25);
        panel.add(txtName);

        // PRICE
        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(30, 120, 120, 25);
        panel.add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(150, 120, 180, 25);
        panel.add(txtPrice);

        // COMPANY
        JLabel lblCompany = new JLabel("Company:");
        lblCompany.setBounds(30, 160, 120, 25);
        panel.add(lblCompany);

        txtCompany = new JTextField();
        txtCompany.setBounds(150, 160, 180, 25);
        panel.add(txtCompany);

        // FEATURED
        JLabel lblFeatured = new JLabel("Featured:");
        lblFeatured.setBounds(30, 200, 120, 25);
        panel.add(lblFeatured);

        chkFeatured = new JCheckBox();
        chkFeatured.setBounds(150, 200, 50, 25);
        panel.add(chkFeatured);

        // SAVE BUTTON
        btnSave = new JButton("Save Product");
        btnSave.setBounds(50, 250, 130, 35);
        panel.add(btnSave);

        // CLEAR BUTTON
        btnClear = new JButton("Clear");
        btnClear.setBounds(210, 250, 120, 35);
        panel.add(btnClear);

        // ADD PANEL TO FRAME
        add(panel);

        // BUTTON EVENTS
        saveProduct();
        clearForm();
    }

    // SAVE PRODUCT METHOD
    private void saveProduct() {
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = txtName.getText();
                    double price = Double.parseDouble(txtPrice.getText());
                    String company = txtCompany.getText();
                    boolean featured = chkFeatured.isSelected();
                    // CREATE PRODUCT OBJECT
                    ProductModel product = new ProductModel(
                            name,
                            price,
                            featured,
                            company
                    );
                    // CALL API
                    boolean success = productService.createProduct(product);
                    if (success) {
                        JOptionPane.showMessageDialog( null,  "Product Saved Successfully!" );
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog( null, "Failed To Save Product" );
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(  null,  "Invalid Input: " + ex.getMessage()
                    );
                }
            }
        });
    }

    // CLEAR BUTTON METHOD
    private void clearForm() {

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                clearFields();
            }
        });
    }

    // CLEAR FIELDS
    private void clearFields() {

        txtName.setText("");
        txtPrice.setText("");
        txtCompany.setText("");
        chkFeatured.setSelected(false);
    }
}
