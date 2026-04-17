<html>
<head>
<title>Student Management</title>

<style>
body{
font-family: Arial;
background: linear-gradient(135deg,#667eea,#764ba2);
height:100vh;
display:flex;
justify-content:center;
align-items:center;
margin:0;
}

.container{
background:white;
padding:40px;
border-radius:10px;
text-align:center;
box-shadow:0 10px 25px rgba(0,0,0,0.2);
width:300px;
}

h1{
margin-bottom:30px;
}

button{
width:100%;
padding:12px;
margin:10px 0;
border:none;
border-radius:5px;
background:#667eea;
color:white;
font-size:16px;
cursor:pointer;
}

button:hover{
background:#5563d6;
}

a{
text-decoration:none;
color:white;
}
</style>

</head>

<body>

<div class="container">

<h1>Student CRUD</h1>

<button><a href="insert.jsp">INSERT</a></button>

<button><a href="fall">FETCH ALL</a></button>

<button><a href="dall">DELETE ALL</a></button>

<button><a href="fetchbyid.jsp">FETCH BY ID</a></button>

<button><a href="deletebyid.jsp">DELETE BY ID</a></button>

</div>

</body>
</html>