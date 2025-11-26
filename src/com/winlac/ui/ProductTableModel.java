package com.winlac.ui;

import com.winlac.model.Product;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ProductTableModel extends AbstractTableModel {
    private final String[] cols = {"ID", "Name", "Quantity", "Price", "Supplier", "Min Stock", "Reorder?"};
    private List<Product> products;

    public ProductTableModel(List<Product> products) { this.products = products; }

    public void setProducts(List<Product> products) { this.products = products; fireTableDataChanged(); }

    @Override public int getRowCount() { return products.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int column) { return cols[column]; }

    @Override
    public Object getValueAt(int row, int col) {
        Product p = products.get(row);
        return switch (col) {
            case 0 -> p.getId();
            case 1 -> p.getName();
            case 2 -> p.getQuantity();
            case 3 -> p.getPrice();
            case 4 -> p.getSupplier();
            case 5 -> p.getMinStock();
            case 6 -> p.getQuantity() < p.getMinStock() ? "YES" : "";
            default -> "";
        };
    }

    public Product getProductAt(int row) { return products.get(row); }
}
