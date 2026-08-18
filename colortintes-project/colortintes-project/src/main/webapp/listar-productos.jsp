<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html><head><title>ColorTintes</title></head><body>
<h1>Productos - ColorTintes</h1>
<table border="1"><tr><th>ID</th><th>Nombre</th><th>Marca</th><th>Precio</th></tr>
<c:forEach var="p" items="${productos}">
<tr><td>${p.idProducto}</td><td>${p.nombre}</td><td>${p.marca}</td><td>$${p.precioUnitario}</td></tr>
</c:forEach></table></body></html>
