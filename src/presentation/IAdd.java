package presentation;

import dao.GestionProduit;
import entities.Product;

import javax.swing.*;
import java.awt.*;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

public class IAdd extends JFrame {
    JLabel addp = new JLabel("Add New Product", SwingConstants.CENTER);
    JLabel name1 = new JLabel("Name:");
    JTextField namef = new JTextField(15);
    JLabel price1 = new JLabel("Price:");
    JTextField pricef = new JTextField(15);
    JLabel qte1 = new JLabel("Quantity:");
    JTextField qtef = new JTextField(15);
    JLabel cat = new JLabel("Category:");

    JRadioButton r1 = new JRadioButton("Phone");
    JRadioButton r2 = new JRadioButton("Laptop");
    JRadioButton r3 = new JRadioButton("Accessories");
    ButtonGroup gb = new ButtonGroup();

    JButton addbtn = new JButton("Add");
    JButton canbtn = new JButton("Cancel");
    JButton clean = new JButton("Clear");

    GestionProduit gest = new GestionProduit();

    public IAdd() {
        super("Add Product");

        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        addp.setFont(new Font("Arial", Font.BOLD, 20));
        addp.setForeground(new Color(0, 102, 204));
        add(addp, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(name1, gbc);
        gbc.gridx = 1;
        formPanel.add(namef, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(price1, gbc);
        gbc.gridx = 1;
        formPanel.add(pricef, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(qte1, gbc);
        gbc.gridx = 1;
        formPanel.add(qtef, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(cat, gbc);
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        gb.add(r1); gb.add(r2); gb.add(r3);
        radioPanel.add(r1);
        radioPanel.add(r2);
        radioPanel.add(r3);
        radioPanel.setBorder(BorderFactory.createTitledBorder("Select Category"));
        gbc.gridx = 1;
        formPanel.add(radioPanel, gbc);
        add(formPanel, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.add(addbtn);
        buttonPanel.add(clean);
        buttonPanel.add(canbtn);

        add(buttonPanel, BorderLayout.SOUTH);

        addbtn.addActionListener(e -> {
            String namet = namef.getText().trim();
            String pricetext = pricef.getText().trim();
            String qttext = qtef.getText().trim();

            if (namet.isEmpty() || pricetext.isEmpty() || qttext.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String type = "";
            if (r1.isSelected()) type = "Phone";
            else if (r2.isSelected()) type = "Laptop";
            else if (r3.isSelected()) type = "Accessories";
            else {
                JOptionPane.showMessageDialog(this, "Please select a category.", "Category Missing", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double pricet = parseDouble(pricetext);
                int qtet = parseInt(qttext);
                gest.addProduct(new Product(namet, pricet, type, qtet));
                JOptionPane.showMessageDialog(this, "Product added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        clean.addActionListener(e -> {
            namef.setText("");
            pricef.setText("");
            qtef.setText("");
            gb.clearSelection();
        });

        canbtn.addActionListener(e -> {
            new Main();
            dispose();
        });

        setVisible(true);
    }
}
