<%@page import="entities.produit"%>
<%@page import="java.util.List"%>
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


<% List <produit> liste=(List<produit>)request.getAttribute("listeproduit");%>
<div class="container"> 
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
 </tr>
 <% for (produit p:liste){ %>
<tr> 
<td> <%=p.getId() %></td>
<td> <%=p.getNom() %></td>
<td> <%=p.getPrix() %></td>
<td> <%=p.getQuantite() %></td>
</tr>
<%} %>
 </table>
</div> </div></div>


</body>
</html>