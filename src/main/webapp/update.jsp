<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="update">
<input type="number" name="id" value="<%=request.getParameter("id")%>" hidden=""><br>
<input type="text" name="name" value="<%=request.getParameter("name")%>"><br>
<input type="email" name="email" value="<%=request.getParameter("email")%>"><br>
<input type="password" name="password" value="<%=request.getParameter("password")%>"><br>
<button>Update</button>



</form>

</body>
</html>