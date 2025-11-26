package com.winlac;

import com.winlac.model.ProductDAO;
import com.winlac.ui.MainFrame;
import com.winlac.util.CSVHelper;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        String file = CSVHelper.DEFAULT_FILE;
        ProductDAO dao = new ProductDAO(file);

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(dao);
            frame.setVisible(true);
        });
    }
}