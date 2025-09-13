<%@ page import="java.util.*,com.ecommerce.model.Product" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Cart</title></head><body>
<h2>Your Cart</h2>
<p><a href="${pageContext.request.contextPath}/products">Continue Shopping</a></p>
<table border="1">
<tr><th>Name</th><th>Price</th></tr>
<c:forEach var="it" items="${items}">
  <tr><td>${it.name}</td><td>${it.price}</td></tr>
</c:forEach>
</table>
<form method="post" action="${pageContext.request.contextPath}/checkout">
  <button type="submit">Place Order (Mock)</button>
</form>
</body></html>
