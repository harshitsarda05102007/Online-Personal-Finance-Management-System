<%@ page contentType="text/html;charset=UTF-8" %>
<% if(session.getAttribute("userId")==null){ response.sendRedirect("index.jsp"); return; } %>
<!DOCTYPE html><html><head><title>FinanceGuard - Admin Security Console</title><link rel="stylesheet" href="css/style.css"></head>
<body><nav class="navbar"><div class="brand">FinanceGuard Admin Console</div><div class="nav-right"><a href="expenses" class="btn-logout" style="background:#0284c7">User Portal</a><a href="logout" class="btn-logout">Logout</a></div></nav>
<main class="container"><section class="card"><h2>User Role & Access Directory</h2><table><thead><tr><th>Full Name</th><th>Email</th><th>Role</th><th>Status</th></tr></thead><tbody>
<tr><td>Abhinav Bhadoriya</td><td>abhinav@example.com</td><td>USER</td><td>ACTIVE</td></tr>
<tr><td>Harshit Sarda</td><td>harshit@example.com</td><td>USER</td><td>ACTIVE</td></tr>
<tr><td>System Admin</td><td>admin@platform.com</td><td>ADMIN</td><td>ACTIVE</td></tr>
</tbody></table></section>
<section class="card"><h2>Security Audit Log Trail</h2><table><thead><tr><th>Triggered Action</th><th>Actor</th><th>Origin IP</th><th>Timestamp</th></tr></thead><tbody>
<tr><td>CREATE_EXPENSE_JDBC</td><td>abhinav@example.com</td><td>127.0.0.1</td><td>2026-12-10 15:30:00</td></tr>
<tr><td>ADMIN_AUDIT_CHECK</td><td>admin@platform.com</td><td>127.0.0.1</td><td>2026-12-10 15:32:10</td></tr>
</tbody></table></section></main></body></html>
