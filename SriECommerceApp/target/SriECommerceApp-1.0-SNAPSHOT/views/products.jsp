<%@ page import="java.util.*,com.ecommerce.model.Product" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Products</title></head><body>
<h2>Products</h2>
<p><a href="${pageContext.request.contextPath}/">Home</a> | <a href="${pageContext.request.contextPath}/cart">Cart</a></p>
<table border="1">
<tr><th>Name</th><th>Price</th><th>Action</th></tr>
<c:forEach var="p" items="${products}">
  <tr>
    <td>${p.name}</td>
    <td>${p.price}</td>
    <td>
      <form method="post" action="${pageContext.request.contextPath}/cart/add">
        <input type="hidden" name="productId" value="${p.id}" />
        <button type="submit">Add to cart</button>
      </form>
    </td>
  </tr>
</c:forEach>
</table>
</body></html>
