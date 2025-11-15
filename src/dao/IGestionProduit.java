package dao;

import entities.Product;

import java.util.List;

public interface IGestionProduit {
    void addProduct(Product p);
    void deleteProduct(int id);
    List<Product> rechercheParMC (String mc);
    void updateProduct(int id, String newName, double newPrice,String newType,int newqte);
    List<Product> getAllProduct();
    List<Product> getProductByCategory(String Category);
    Product getProductById(int id);
    List<Product> trierListeProductsParNom();
    List<Product> trierListeProductsParPrice();
    void updateProductPrice(int id, double newPrice);


}
