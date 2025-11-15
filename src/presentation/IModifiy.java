package presentation;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

import dao.GestionProduit;

public class IModifiy extends JFrame {
    JLabel mod = new JLabel("Update Page", SwingConstants.CENTER);
    JLabel name2 = new JLabel("Name:");
    JTextField namef2 = new JTextField(15);
    JLabel price2 = new JLabel("Price:");
    JTextField pricef2 = new JTextField(15);
    JLabel qte2 = new JLabel("Quantity:");
    JTextField qtef2 = new JTextField(15);
    JLabel cat2 = new JLabel("Category:");

    JRadioButton r1 = new JRadioButton("Phone");
    JRadioButton r2 = new JRadioButton("Laptop");
    JRadioButton r3 = new JRadioButton("Accessories");
    ButtonGroup gb = new ButtonGroup();

    JButton modbtn = new JButton("Modify");
    JButton canbtn = new JButton("Cancel");
    JButton clean = new JButton("Clean");

    JPanel pan1 = new JPanel(new GridLayout(5, 2, 10, 10));
    JPanel pan2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JPanel pan3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

    JLabel idn = new JLabel("Id:");
    JTextField id1 = new JTextField(15);

    GestionProduit gest = new GestionProduit();

    public IModifiy() {
        super("Update A Product");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        mod.setFont(new Font("Arial", Font.BOLD, 20));
        mod.setForeground(Color.BLUE);
        mod.setBorder(new EmptyBorder(10, 10, 10, 10));
        add(mod, BorderLayout.NORTH);
        gb.add(r1);
        gb.add(r2);
        gb.add(r3);
        pan1.setBorder(new EmptyBorder(20, 30, 10, 30));
        pan1.add(idn);
        pan1.add(id1);
        pan1.add(name2);
        pan1.add(namef2);
        pan1.add(price2);
        pan1.add(pricef2);
        pan1.add(qte2);
        pan1.add(qtef2);
        pan1.add(cat2);
        pan2.add(r1);
        pan2.add(r2);
        pan2.add(r3);
        pan1.add(pan2);
        add(pan1, BorderLayout.CENTER);
        pan3.add(modbtn);
        pan3.add(clean);
        pan3.add(canbtn);
        add(pan3, BorderLayout.SOUTH);


        modbtn.addActionListener(e -> {
            try {
                int id2 = parseInt(id1.getText());
                String namet2 = namef2.getText();
                double pricet2 = parseDouble(pricef2.getText());
                int qtet2 = parseInt(qtef2.getText());

                if (namet2.isEmpty() || pricef2.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Attention: some fields are empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String type2 = "";
                if (r1.isSelected()) type2 = "Phone";
                else if (r2.isSelected()) type2 = "Laptop";
                else if (r3.isSelected()) type2 = "Accessories";

                gest.updateProduct(id2, namet2, pricet2, type2, qtet2);
                JOptionPane.showMessageDialog(this, "Product updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format in ID, price, or quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });


        clean.addActionListener(e -> {
            id1.setText("");
            namef2.setText("");
            pricef2.setText("");
            qtef2.setText("");
            gb.clearSelection();
        });

        canbtn.addActionListener(e -> {
            new Main();
            dispose();
        });

        pack();
        setVisible(true);
    }
}
