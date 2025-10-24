<%@page import="entities.produit"%>
<%@page import="java.util.List"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<%@ include file="nav.html" %>


<div class="container"> 
<div class="formulaire">
<br>
<form action="search" method="get">
    <input class="form" type="text" name="mc" placeholder="Rechercher un produit..." value="${mc}">
    <button class="btn btn-primary" type="submit">Rechercher</button>
</form>

    </div>
<br>
<br>
<div class="card">
<div class="card-header">
<h2> Liste des Produits</h2> </div>
<div class="card_body">
<table class="table">
<tr> 
  <th>ID</th>
  <th>Nom</th>
  <th>Prix</th>
  <th> Quantité</th>
  <th>actions</th>
 </tr>
 <c:forEach items="${listeproduit}" var="p">
<tr> 
<td> ${p.id} </td>
<td> ${p.nom} </td>
<td> ${p.prix} </td>
<td> ${p.quantite} </td>
<td>
<a href="delete?id=${p.id}" class="btn btn-danger">Supprimer</a>

<a href="update?id=${p.id }" class="btn btn-warning">update</a></td>
</tr>
</c:forEach>
 </table>
</div> </div></div>


</body>
</html>