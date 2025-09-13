<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Register</title></head><body>
<h2>User Register</h2>
<form method="post" action="${pageContext.request.contextPath}/user/register">
  Name: <input name="name"/><br/>
  Email: <input name="email"/><br/>
  Password: <input type="password" name="password"/><br/>
  Phone: <input name="phone"/><br/>
  <button type="submit">Register</button>
</form>
<p><a href="${pageContext.request.contextPath}/views/login.jsp">Login</a></p>
</body></html>
