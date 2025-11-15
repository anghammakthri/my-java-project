package presentation;

import dao.GestionProduit;
import entities.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Affichage extends JFrame {
    JLabel txt = new JLabel("Select a category:");
    String[] categories = {"All", "Phone", "Laptop", "Accessories"};
    JComboBox<String> cmb = new JComboBox<>(categories);
    JLabel rech = new JLabel("Search With Name:");
    JTextField rech1 = new JTextField();
    JButton btn = new JButton("Quit");
    TableModele tm = new TableModele();
    JTable table = new JTable(tm);
    JScrollPane jsp = new JScrollPane(table);
    JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
    JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
    private GestionProduit gest = new GestionProduit();

    public Affichage() {
        super("Display Products");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(700, 450);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
        txt.setFont(new Font("Arial", Font.BOLD, 14));
        cmb.setPreferredSize(new Dimension(150, 30));
        cmb.setFont(new Font("Arial", Font.PLAIN, 13));
        p1.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        p1.setBackground(Color.WHITE);
        rech.setFont(new Font("Arial", Font.BOLD, 14));
        rech1.setPreferredSize(new Dimension(200, 30));
        rech1.setFont(new Font("Arial", Font.PLAIN, 13));
        p2.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        p2.setBackground(Color.WHITE);
        p1.add(txt);
        p1.add(cmb);
        p2.add(rech);
        p2.add(rech1);
        JPanel np = new JPanel();
        np.setLayout(new BoxLayout(np, BoxLayout.Y_AXIS));
        np.add(p1);
        np.add(p2);
        add(np, BorderLayout.NORTH);
        table.setFillsViewportHeight(true);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        add(jsp, BorderLayout.CENTER);
        styleButton(btn, new Color(200, 0, 0));
        JPanel sp = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        sp.add(btn);
        sp.setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 15));
        add(sp, BorderLayout.SOUTH);
        tm.charger(gest.getAllProduct());
        cmb.addActionListener(e -> {
            String selected = (String) cmb.getSelectedItem();
            if ("All".equals(selected)) {
                tm.charger(gest.getAllProduct());
            } else {
                tm.charger(gest.getProductByCategory(selected));
            }
        });
        rech1.addActionListener(e -> {
            String mc = rech1.getText().toLowerCase();
            if (!mc.isEmpty()) {
                tm.charger(gest.rechercheParMC(mc));
            } else {
                tm.charger(gest.getAllProduct());
            }
        });
        btn.addActionListener(e -> {
            new Main();
            dispose();
        });
        setVisible(true);
    }
    private void styleButton(JButton button, Color bgColor) {
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(120, 35));
    }
}
