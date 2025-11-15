package presentation;

import dao.GestionProduit;

import javax.swing.*;
import java.awt.*;

public class Delete extends JFrame {
    TableModele tm = new TableModele();
    JTable table = new JTable(tm);
    JScrollPane jsp = new JScrollPane(table);
    JButton del1=new JButton("Delete");
    JButton qt=new JButton("Quit");
    JPanel p=new JPanel();
    private GestionProduit gest = new GestionProduit();
    public Delete(){
        super("Delete Product");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(700, 450);
        setLayout(new BorderLayout(10, 10));
        setVisible(true);
        add(jsp);
        p.add(del1);
        p.add(qt);
        add(p,BorderLayout.SOUTH);
        tm.charger(gest.getAllProduct());
        del1.addActionListener(e -> {
            int index = table.getSelectedRow();
            if(index==-1)
                JOptionPane.showMessageDialog(this,"select a row");
            else{
                int idt=(int)tm.getValueAt(index,0);
                gest.deleteProduct(idt);
                tm.charger(gest.getAllProduct());
            }
        });
        qt.addActionListener(e -> {
            new Main();
            dispose();
        });

    }

}
