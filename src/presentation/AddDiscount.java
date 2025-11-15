package presentation;

import dao.GestionProduit;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddDiscount extends JFrame {
    JLabel dis = new JLabel("Enter Discount Percentage:");
    JTextField txtdis = new JTextField(10);
    JButton btndis = new JButton("Apply Discount");
    JButton btnClose = new JButton("Close");
    TableModele tm = new TableModele();
    JTable table = new JTable(tm);
    JScrollPane jsp = new JScrollPane(table);
    private GestionProduit gest = new GestionProduit();

    public AddDiscount() {
        super("Apply Discount to Products");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(600, 400);
        setLayout(new BorderLayout(10, 10));
        JPanel tp = new JPanel();
        tp.add(dis);
        tp.add(txtdis);
        tp.add(btndis);
        add(tp, BorderLayout.NORTH);
        table.setFillsViewportHeight(true);
        table.setRowHeight(25);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        add(jsp, BorderLayout.CENTER);
        JPanel bp = new JPanel();
        bp.add(btnClose);
        add(bp, BorderLayout.SOUTH);
        tm.charger(gest.getAllProduct());
        btndis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double discount = Double.parseDouble(txtdis.getText());

                    if (discount >= 100) {
                        JOptionPane.showMessageDialog(null, "Discount percentage must be less than 100.");
                        return;
                    }

                    int[] rows = table.getSelectedRows();
                    for (int row : rows) {
                        int productId = (int) tm.getValueAt(row, 0);
                        double origPrice = (double) tm.getValueAt(row, 2);
                        double disprice = applyDiscount(origPrice, discount);
                        gest.updateProductPrice(productId, disprice);
                    }
                    tm.charger(gest.getAllProduct());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid discount percentage.");
                }
            }
        });

        btnClose.addActionListener(e -> {
            new Main();
            dispose();
        });

        setVisible(true);
    }

    private double applyDiscount(double price, double discountPercentage) {
        return price - (price * discountPercentage / 100);
    }
}
