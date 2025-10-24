<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<div class="container">
<%@ include file="nav.html" %>
<div class="card">
<div class="card-header">
<h2> Ajouter Produit</h2> </div>
<div class="card-body">
    <h2>Ajouter un Produit</h2></div>
<div class="card-body">
<form method="post" action="ajouter">
  <div class="form-group">
    <label for="nom">Nom</label>
    <input type="text" class="form-control" id="nom" name="nom">
  </div>
    <div class="form-group">
    <label for="prix">Prix</label>
    <input type="number" class="form-control" id="prix" name="prix">
  </div>
  <div class="form-group">
    <label for="quantité">Quantité</label>
    <input type="number" class="form-control" id="quantite" name="quantite">
  </div>
  <button type="submit" class="btn btn-primary">Ajouter</button>
</form>
</div>
</div></div>
</body>
</html>