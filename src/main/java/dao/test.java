package dao;

import entities.produit;
import java.util.List;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        IGestionProduitimp dao = new IGestionProduitimp();
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Prix : ");
        double prix = sc.nextDouble();

        System.out.print("Quantité : ");
        int quantite = sc.nextInt();

        produit p = new produit(0, nom, prix, quantite);
        dao.addProduct(p);

        System.out.println("\n Produit ajouté avec succès !");

        
        
        List<produit> produits = dao.getAllProduct();
        for (produit pr : produits) {
            System.out.println(pr);
        }

        // 🔹 Recherche par ID
        System.out.print("\nEntrez un ID du produit à rechercher : ");
        int id = sc.nextInt();
        produit p2 = dao.getProduct(id);
        if (p2 != null) {
            System.out.println("Produit trouvé : " + p2);
        } else {
            System.out.println("Aucun produit trouvé avec cet ID.");
        }

        sc.nextLine(); 
        System.out.print("\nEntrez un mot-clé pour la recherche par nom : ");
        String mc = sc.nextLine();

        List<produit> produitsTrouves = dao.getProduitByNom(mc);
       
        if (produitsTrouves.isEmpty()) {
            System.out.println("Aucun produit trouvé contenant \"" + mc + "\".");
        } else {
            for (produit pr : produitsTrouves) {
                System.out.println(pr);
            }
        }

        System.out.print("\nEntrez l'ID du produit à modifier : ");
        int idUpdate = sc.nextInt();
        produit prodToUpdate = dao.getProduct(idUpdate);
        if (prodToUpdate != null) {
            System.out.println("Produit sélectionné : " + prodToUpdate);

            sc.nextLine(); 
            System.out.print("Nouveau nom : ");
            String newNom = sc.nextLine();

            System.out.print("Nouveau prix : ");
            double newPrix = sc.nextDouble();

            System.out.print("Nouvelle quantité : ");
            int newQuantite = sc.nextInt();

            prodToUpdate.setNom(newNom);
            prodToUpdate.setPrix(newPrix);
            prodToUpdate.setQuantite(newQuantite);

            dao.updateProduct(prodToUpdate);
            

      
        System.out.print("\nEntrez l'ID du produit à supprimer : ");
        int idDelete = sc.nextInt();
        dao.deleteProduct(idDelete);
        

        
        List<produit> produitsFinal = dao.getAllProduct();
        for (produit pr : produitsFinal) {
            System.out.println(pr);
        }

        sc.close();
    }
}
}
