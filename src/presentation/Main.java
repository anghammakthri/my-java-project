package presentation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main extends JFrame {

    JButton add = new JButton("Add a Product");
    JButton modi = new JButton("Update a Product");
    JButton aff = new JButton("Show Products");
    JButton tri = new JButton("Sort Products");
    JButton del=new JButton("Delete a Product");
    JButton dis=new JButton("Apply Discount");

    JPanel panel = new JPanel(new GridLayout(4, 1, 15, 15));
    JLabel main = new JLabel("Main Page", SwingConstants.CENTER);

    public Main() {
        setTitle("Product Management");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        main.setFont(new Font("Arial", Font.BOLD, 24));
        main.setForeground(new Color(30, 144, 255));
        main.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(main, BorderLayout.NORTH);


        JButton[] buttons = {add, modi, aff, tri,del,dis};
        for (JButton btn : buttons) {
            btn.setFocusPainted(false);
            btn.setBackground(new Color(70, 130, 180));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("SansSerif", Font.BOLD, 16));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));


            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(100, 149, 237));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(70, 130, 180));
                }
            });

            panel.add(btn);
        }

        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        add(panel, BorderLayout.CENTER);


        add.addActionListener(e -> {
            new IAdd();
            dispose();
        });

        modi.addActionListener(e -> {
            new IModifiy();
            dispose();
        });

        aff.addActionListener(e -> {
            new Affichage();
            dispose();
        });

        tri.addActionListener(e -> {
            new Sort();
            dispose();
        });
        del.addActionListener(e -> {
            new Delete();
            dispose();
        });
        dis.addActionListener(e -> {
            new AddDiscount();
            dispose();
        });

        setVisible(true);
    }
}
