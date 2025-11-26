package com.winlac.util;

import com.winlac.model.Product;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class CSVHelper {
    public static final String DEFAULT_FILE = System.getProperty("user.home") + File.separator + "winlac_inventory.csv";
    private static final String SEP = ",";

    public static void save(List<Product> products, String path) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(path))) {
            bw.write("id,name,quantity,price,supplier,minStock");
            bw.newLine();
            for (Product p : products) {
                bw.write(escape(p.getId()) + SEP +
                        escape(p.getName()) + SEP +
                        p.getQuantity() + SEP +
                        p.getPrice() + SEP +
                        escape(p.getSupplier()) + SEP +
                        p.getMinStock());
                bw.newLine();
            }
        }
    }

    public static List<Product> load(String path) throws IOException {
        List<Product> list = new ArrayList<>();
        Path p = Paths.get(path);
        if (!Files.exists(p)) return list;
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    list.add(new Product(
                            parts[0], parts[1],
                            Integer.parseInt(parts[2]),
                            Double.parseDouble(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5])
                    ));
                }
            }
        }
        return list;
    }

    private static String escape(String s) { return s.replace(",", " "); }
}
