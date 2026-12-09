<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html><head><title>FinanceGuard Login</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="auth-box"><h2>FinanceGuard</h2>
<% if(request.getAttribute("error")!=null){ %><p class="error"><%=request.getAttribute("error")%></p><% } %>
<form action="login" method="post">
<input type="email" name="email" placeholder="abhinav@example.com" required>
<input type="password" name="password" placeholder="admin123" required>
<button type="submit" class="btn">Sign In</button>
</form></div></body></html>
