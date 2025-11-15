package dao;

import dao.IGestionProduit;
import entities.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GestionProduit implements IGestionProduit {
    private Connection cx = SingletonConnection.getConnection();
    List <Product> list=new ArrayList<>();
    @Override
    public void addProduct(Product p) {
        try{
            PreparedStatement st=cx.prepareStatement("insert into product(nom,prix,type,qte) values(?,?,?,?)");
            st.setString(1,p.getName());
            st.setDouble(2,p.getPrice());
            st.setString(3,p.getType());
            st.setInt(4,p.getQte());
            st.executeUpdate();
        }catch(SQLException e1){
            e1.printStackTrace();
        }
    }

    @Override
    public void deleteProduct(int id) {
        try {
            PreparedStatement st = cx.prepareStatement("delete from product where idprod=?");
            st.setInt(1,id);
            st.executeUpdate();
        }catch (SQLException e1){
            e1.printStackTrace();
        }
    }

    @Override
    public List<Product> rechercheParMC(String mc) {
        List<Product> res = new ArrayList<>();
        try{
            PreparedStatement ps=cx.prepareStatement("select * from product where nom like ?");
            ps.setString(1,"%"+mc+"%");
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Product p=new Product();
                p.setId(rs.getInt(1));
                p.setName(rs.getString(2));
                p.setPrice(rs.getDouble(3));
                p.setType(rs.getString(4));
                p.setQte(rs.getInt(5));
                res.add(p);
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return res;
    }



    @Override

        public Product getProductById(int id) {
            try {
                PreparedStatement ps = cx.prepareStatement("SELECT * FROM product WHERE idprod = ?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    return new Product(
                            rs.getInt("idprod"),
                            rs.getString("nom"),
                            rs.getDouble("prix"),
                            rs.getString("type"),
                            rs.getInt("qte")
                    );
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }




    @Override
    public void updateProduct(int id, String newName, double newPrice, String newType,int newqte) {
        try{
            PreparedStatement ps=cx.prepareStatement("UPDATE product SET nom = ?, prix = ?, type = ?, qte = ? WHERE idprod = ?");
            ps.setString(1, newName);
            ps.setDouble(2, newPrice);
            ps.setString(3, newType);
            ps.setInt(4, newqte);
            ps.setInt(5, id);
            int row = ps.executeUpdate();
            if (row > 0) {
            //memoire update
                Product p = getProductById(id);
                if (p != null) {
                    p.setName(newName);
                    p.setPrice(newPrice);
                    p.setType(newType);
                    p.setQte(newqte);
        }
            else{
                System.out.println("No product found with ID: " + id);
            }
            }
    } catch (SQLException e) {
            e.printStackTrace();
        }}

        @Override
    public List<Product> getAllProduct() {
            List<Product> liste=new ArrayList<>();
            try{
                PreparedStatement ps =cx.prepareStatement("select * from product");
                ResultSet rs = ps.executeQuery();
                while (rs.next()){
                    Product p = new Product();
                    p.setId(rs.getInt(1));
                    p.setName(rs.getString(2));
                    p.setPrice(rs.getDouble(3));
                    p.setType(rs.getString(4));
                    p.setQte(rs.getInt(5));
                    liste.add(p);
                }
            }
            catch (SQLException e){
                e.printStackTrace();
            }
            return liste;
    }
    @Override
    public List<Product> trierListeProductsParPrice() {
        List<Product> liste = new ArrayList<>();

        try {
            PreparedStatement ps =cx.prepareStatement("SELECT * FROM product");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("idprod"));
                product.setName(rs.getString("nom"));
                product.setPrice(rs.getDouble("prix"));
                product.setType(rs.getString("type"));
                product.setQte(rs.getInt("qte"));

                liste.add(product);
            }


            Collections.sort(liste, new Comparator<Product>() {
                @Override
                public int compare(Product p1, Product p2) {
                    return Double.compare(p1.getPrice(), p2.getPrice());
                }
            });



        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    @Override
    public List<Product> trierListeProductsParNom() {
        List<Product> liste = new ArrayList<>();

        try {
            PreparedStatement ps =cx.prepareStatement("SELECT * FROM product");
             ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("idprod"));
                product.setName(rs.getString("nom"));
                product.setPrice(rs.getDouble("prix"));
                product.setType(rs.getString("type"));
                product.setQte(rs.getInt("qte"));

                liste.add(product);
            }


            Collections.sort(liste, new Comparator<Product>() {
                @Override
                public int compare(Product p1, Product p2) {
                    return p1.getName().compareTo(p2.getName());
                }
            });




        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }


        @Override
    public List<Product> getProductByCategory(String category) {
        List<Product> list = new ArrayList<>();
        try {
            PreparedStatement ps = cx.prepareStatement("SELECT * FROM product WHERE type = ?");
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Product p = new Product(
                        rs.getInt("idprod"),
                        rs.getString("nom"),
                        rs.getDouble("prix"),
                        rs.getString("type"),
                        rs.getInt("qte")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public void updateProductPrice(int id, double newPrice) {
        try {
            PreparedStatement st = cx.prepareStatement("UPDATE product SET prix = ? WHERE idprod = ?");
            st.setDouble(1, newPrice);
            st.setInt(2, id);
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}


