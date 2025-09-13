<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Login</title></head><body>
<h2>Login</h2>
<form method="post" action="${pageContext.request.contextPath}/user/login">
  Email: <input name="email"/><br/>
  Password: <input type="password" name="password"/><br/>
  <button type="submit">Login</button>
</form>
<p><a href="${pageContext.request.contextPath}/views/register.jsp">Register</a></p>
</body></html>
