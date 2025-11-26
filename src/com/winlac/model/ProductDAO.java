package com.winlac.model;

import com.winlac.util.CSVHelper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDAO {
    private final List<Product> products = new ArrayList<>();
    private final String filePath;

    public ProductDAO(String filePath) { this.filePath = filePath; }

    public void load() {
        try {
            products.clear();
            products.addAll(CSVHelper.load(filePath));
        } catch (IOException e) {}
    }

    public void save() throws IOException { CSVHelper.save(products, filePath); }

    public List<Product> getAll() { return new ArrayList<>(products); }

    public void add(Product p) { products.add(p); }

    public void update(Product p) {
        Optional<Product> opt = products.stream().filter(x -> x.getId().equals(p.getId())).findFirst();
        opt.ifPresent(old -> {
            old.setName(p.getName());
            old.setQuantity(p.getQuantity());
            old.setPrice(p.getPrice());
            old.setSupplier(p.getSupplier());
            old.setMinStock(p.getMinStock());
        });
    }

    public void delete(String id) { products.removeIf(p -> p.getId().equals(id)); }

    public List<Product> searchByName(String q) {
        String ql = q == null ? "" : q.toLowerCase();
        List<Product> out = new ArrayList<>();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(ql)) out.add(p);
        }
        return out;
    }

    public Product findById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
}
