package dao;
import java.util.List;
import entities.produit;

public interface IGestionProduit {
produit addProduct(produit p);
List <produit> getAllProduct();
produit getProduct(int id);
List <produit> getProduitByNom(String nom);
void deleteProduct(int id);
void updateProduct(produit p);
}
