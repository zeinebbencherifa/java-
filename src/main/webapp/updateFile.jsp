<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="entities.produit" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifier Produit</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<div class="container">
    <%@ include file="nav.html" %>
    <div class="card mt-4">
        <div class="card-header">
            <h2>Modifier un Produit</h2>
        </div>
        <div class="card-body">
            <%
                // Récupérer le produit envoyé depuis le servlet
                produit p = (produit) request.getAttribute("produit");
            %>
            <form method="post" action="modifier">
                <input type="hidden" name="id" value="<%= p.getId() %>">

                <div class="form-group mb-3">
                    <label for="nom">Nom</label>
                    <input type="text" class="form-control" id="nom" name="nom" 
                           value="<%= p.getNom() %>" required>
                </div>

                <div class="form-group mb-3">
                    <label for="prix">Prix</label>
                    <input type="number" class="form-control" id="prix" name="prix" 
                           value="<%= p.getPrix() %>" required>
                </div>

                <div class="form-group mb-3">
                    <label for="quantite">Quantité</label>
                    <input type="number" class="form-control" id="quantite" name="quantite" 
                           value="<%= p.getQuantite() %>" required>
                </div>

                <button type="submit" class="btn btn-success">Mettre à jour</button>
                <a href="acceuil" class="btn btn-secondary">Annuler</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
