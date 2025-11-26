package com.winlac.ui;

import com.winlac.model.Product;
import com.winlac.model.ProductDAO;
import com.winlac.util.CSVHelper;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class MainFrame extends JFrame {
    private final ProductDAO dao;
    private final ProductTableModel tableModel;
    private final JTable table;
    private final JTextField searchField = new JTextField(20);

    public MainFrame(ProductDAO dao) {
        super("Winlac Paints - Stock Manager");
        this.dao = dao;
        dao.load();

        tableModel = new ProductTableModel(dao.getAll());
        table = new JTable(tableModel);

        setLayout(new BorderLayout());

        // Top panel
        JPanel top = new JPanel();
        JButton add = new JButton("Add");
        JButton edit = new JButton("Edit");
        JButton delete = new JButton("Delete");
        JButton save = new JButton("Save");
        JButton refresh = new JButton("Refresh");
        JButton searchBtn = new JButton("Search");

        top.add(add); top.add(edit); top.add(delete); top.add(save); top.add(refresh);
        top.add(searchField); top.add(searchBtn);
        add(top, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

        add(new JLabel("Inventory saved at: " + CSVHelper.DEFAULT_FILE),
             BorderLayout.SOUTH);

        add.addActionListener(e -> onAdd());
        edit.addActionListener(e -> onEdit());
        delete.addActionListener(e -> onDelete());
        save.addActionListener(e -> onSave());
        refresh.addActionListener(e -> refreshTable());
        searchBtn.addActionListener(e -> onSearch());

        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void onAdd() {
        ProductDialog dlg = new ProductDialog(this, "Add Product", null);
        dlg.setVisible(true);
        if (dlg.isSaved()) {
            dao.add(dlg.getProduct());
            refreshTable();
        }
    }

    private void onEdit() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Select a product"); return;}
        Product p = tableModel.getProductAt(row);
        ProductDialog dlg = new ProductDialog(this, "Edit Product", p);
        dlg.setVisible(true);
        if (dlg.isSaved()) {
            dao.update(dlg.getProduct());
            refreshTable();
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Select a product"); return;}
        Product p = tableModel.getProductAt(row);
        dao.delete(p.getId());
        refreshTable();
    }

    private void onSave() {
        try { dao.save(); JOptionPane.showMessageDialog(this, "Saved"); }
        catch (IOException e) { JOptionPane.showMessageDialog(this, "Error saving"); }
    }

    private void refreshTable() { tableModel.setProducts(dao.getAll()); }

    private void onSearch() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) refreshTable();
        else {
            List<Product> list = dao.searchByName(q);
            tableModel.setProducts(list);
        }
    }
}
