package presentation;

import entities.Product;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;



public class TableModele extends AbstractTableModel{
    private List<Product> liste=new ArrayList<>();
    private String titres[]={"Id","Name","Price","Type","Quantity"};

    public TableModele() {
    }

    @Override
    public int getRowCount() {
        return liste.size();
    }

    @Override
    public int getColumnCount() {
        return titres.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex){
            case 0:
                return liste.get(rowIndex).getId();
            case 1:
                return liste.get(rowIndex).getName();
            case 2:
                return liste.get(rowIndex).getPrice();
            case 3:
                return liste.get(rowIndex).getType();
            case 4:
                return liste.get(rowIndex).getQte();
        }
        return null;
    }
    @Override
    public String getColumnName(int columnIndex){
        return titres[columnIndex];
    }
    public void charger(List<Product> liste){
        this.liste=liste;
        fireTableDataChanged();
    }
}
