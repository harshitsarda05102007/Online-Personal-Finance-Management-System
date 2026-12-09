<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.financeguard.model.Expense" %>
<% if(session.getAttribute("userId")==null){ response.sendRedirect("index.jsp"); return; }
   List<Expense> list = (List<Expense>) request.getAttribute("expenses");
   Double total = (Double) request.getAttribute("totalOutflow"); if(total==null) total=0.0; %>
<!DOCTYPE html>
<html><head><title>FinanceGuard Dashboard</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="layout">
<aside class="sidebar"><h3>FinanceGuard</h3><p><%=session.getAttribute("userName")%></p><a href="login">Logout</a></aside>
<main class="content"><h2>Total Outflow: ₹<%=String.format("%.2f", total)%></h2>
<form action="expenses" method="post" class="expense-form">
<input type="text" name="title" placeholder="Title" required>
<select name="category"><option>Food</option><option>Fitness</option><option>Bills</option><option>Travel</option></select>
<input type="number" step="0.01" name="amount" placeholder="Amount" required>
<input type="date" name="date" required>
<button type="submit" class="btn">Add Expense</button>
</form>
<table><tr><th>Title</th><th>Category</th><th>Amount</th><th>Date</th><th>Action</th></tr>
<% if(list!=null) for(Expense e:list){ %>
<tr><td><%=e.getTitle()%></td><td><%=e.getCategory()%></td><td>₹<%=e.getAmount()%></td><td><%=e.getDate()%></td>
<td><a href="expenses?action=delete&id=<%=e.getId()%>" class="btn-del">Delete</a></td></tr>
<% } %></table></main></div></body></html>
