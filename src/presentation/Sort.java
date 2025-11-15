package presentation;

import dao.GestionProduit;

import javax.swing.*;
import java.awt.*;

public class Sort extends JFrame {
    JButton btn1 = new JButton("Sort By Name");
    JButton btn2 = new JButton("Sort By Price");
    JButton btn = new JButton("Cancel");
    TableModele tm = new TableModele();
    JTable table = new JTable(tm);
    JScrollPane jsp = new JScrollPane(table);
    JPanel pan = new JPanel();
    private GestionProduit gest = new GestionProduit();

    public Sort() {
        super("Sorted Products");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(jsp, BorderLayout.CENTER);
        pan.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        styleButton(btn1, new Color(0, 123, 255));
        styleButton(btn2, new Color(40, 167, 69));
        styleButton(btn, new Color(220, 53, 69));
        pan.add(btn1);
        pan.add(btn2);
        pan.add(btn);
        add(pan, BorderLayout.SOUTH);
        tm.charger(gest.getAllProduct());
        btn1.addActionListener(e -> tm.charger(gest.trierListeProductsParNom()));
        btn2.addActionListener(e -> tm.charger(gest.trierListeProductsParPrice()));
        btn.addActionListener(e -> {
            new Main();
            dispose();
        });
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(160, 40));
    }
}
