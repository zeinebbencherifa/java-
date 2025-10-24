package dao;

import entities.produit;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IGestionProduitimp implements IGestionProduit {

    @Override
    public produit addProduct(produit p) {
        Connection cx = SingletonConnection.getConnection1();
        try {
            PreparedStatement st = cx.prepareStatement(
                "INSERT INTO t_produit(nom, prix, quantite) VALUES (?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );
            st.setString(1, p.getNom());
            st.setDouble(2, p.getPrix());
            st.setInt(3, p.getQuantite());

            st.executeUpdate();

            ResultSet rs = st.getGeneratedKeys();
            if (rs.next()) {
                p.setId(rs.getInt(1));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return p;
    }

    @Override
    public List<produit> getAllProduct() {
        Connection cx = SingletonConnection.getConnection1();
        List<produit> liste = new ArrayList<>();
        try {
            PreparedStatement ps = cx.prepareStatement("SELECT * FROM t_produit");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                produit p = new produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantite(rs.getInt("quantite"));
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    @Override
    public produit getProduct(int id) {
        Connection cx = SingletonConnection.getConnection1();
        produit p = null;
        try {
            PreparedStatement ps = cx.prepareStatement(
                "SELECT * FROM t_produit WHERE id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantite(rs.getInt("quantite"));
            }
        } catch (SQLException ee) {
            ee.printStackTrace();
        }
        return p;
    }

    @Override
    public List<produit> getProduitByNom(String nom) {
        Connection cx = SingletonConnection.getConnection1();
        List<produit> liste = new ArrayList<>();
        try {
            PreparedStatement ps = cx.prepareStatement(
                "SELECT * FROM t_produit WHERE nom LIKE ?"
            );
            ps.setString(1, "%" + nom + "%"); // recherche partielle
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                produit p = new produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantite(rs.getInt("quantite"));
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    @Override
    public void deleteProduct(int id) {
        Connection cx = SingletonConnection.getConnection1();
        try {
            PreparedStatement ps = cx.prepareStatement(
                "DELETE FROM t_produit WHERE id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Produit supprimé avec succès !");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	@Override
	public void updateProduct(produit p) {
	    Connection cx = SingletonConnection.getConnection1();
	    try {
	        PreparedStatement st = cx.prepareStatement(
	            "UPDATE t_produit SET nom = ?, prix = ?, quantite = ? WHERE id = ?"
	        );
	        st.setString(1, p.getNom());
	        st.setDouble(2, p.getPrix());
	        st.setInt(3, p.getQuantite());
	        st.setInt(4, p.getId()); 

	        st.executeUpdate();
	        System.out.println("Produit mis à jour avec succès !");
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}


  
  
}
