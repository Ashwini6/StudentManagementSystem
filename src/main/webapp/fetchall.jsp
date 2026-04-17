<%@page import="springmvc11.dto.Student"%>
<%@page import="java.util.List"%>

<html>
<head>

<style>

body{
font-family:Arial;
background:#f4f6f9;
padding:40px;
}

table{
width:100%;
border-collapse:collapse;
background:white;
box-shadow:0 5px 15px rgba(0,0,0,0.1);
}

th,td{
padding:12px;
text-align:center;
}

th{
background:#667eea;
color:white;
}

tr:nth-child(even){
background:#f2f2f2;
}

a{
padding:6px 12px;
border-radius:4px;
text-decoration:none;
color:white;
}

.delete{
background:#e74c3c;
}

.edit{
background:#3498db;
}

</style>

</head>

<body>

<h2>Student List</h2>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Password</th>
<th>Delete</th>
<th>Update</th>
</tr>

<%
List<Student> list = (List<Student>)request.getAttribute("data");
for(Student s:list){
%>

<tr>

<td><%=s.getId()%></td>

<td><%=s.getName()%></td>

<td><%=s.getEmail()%></td>

<td><%=s.getPassword()%></td>

<td><a class="delete" href="did?id=<%=s.getId()%>">Delete</a></td>

<td>
<a class="edit"
href="update.jsp?id=<%=s.getId()%>&&name=<%=s.getName()%>&&email=<%=s.getEmail()%>&&password=<%=s.getPassword()%>">
Edit
</a>
</td>

</tr>

<%}%>

</table>

</body>
</html>