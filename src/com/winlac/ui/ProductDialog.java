package com.winlac.ui;

import com.winlac.model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.UUID;

public class ProductDialog extends JDialog {
    JTextField idField = new JTextField(20);
    JTextField nameField = new JTextField(20);
    JTextField qtyField = new JTextField(10);
    JTextField priceField = new JTextField(10);
    JTextField supplierField = new JTextField(20);
    JTextField minStockField = new JTextField(10);
    boolean saved = false;

    public ProductDialog(Window owner, String title, Product existing) {
        super(owner, title, ModalityType.APPLICATION_MODAL);
        setLayout(new GridLayout(0,2,5,5));

        add(new JLabel("ID:")); add(idField);
        add(new JLabel("Name:")); add(nameField);
        add(new JLabel("Quantity:")); add(qtyField);
        add(new JLabel("Price:")); add(priceField);
        add(new JLabel("Supplier:")); add(supplierField);
        add(new JLabel("Min Stock:")); add(minStockField);

        JButton save = new JButton("Save");
        JButton cancel = new JButton("Cancel");
        add(save); add(cancel);

        if (existing != null) {
            idField.setText(existing.getId());
            idField.setEditable(false);
            nameField.setText(existing.getName());
            qtyField.setText("" + existing.getQuantity());
            priceField.setText("" + existing.getPrice());
            supplierField.setText(existing.getSupplier());
            minStockField.setText("" + existing.getMinStock());
        } else {
            idField.setText(UUID.randomUUID().toString().substring(0,8));
            idField.setEditable(false);
        }

        save.addActionListener(e -> { saved = true; setVisible(false); });
        cancel.addActionListener(e -> setVisible(false));

        pack();
        setLocationRelativeTo(owner);
    }

    public boolean isSaved() { return saved; }

    public Product getProduct() {
        return new Product(
                idField.getText(),
                nameField.getText(),
                Integer.parseInt(qtyField.getText()),
                Double.parseDouble(priceField.getText()),
                supplierField.getText(),
                Integer.parseInt(minStockField.getText())
        );
    }
}
