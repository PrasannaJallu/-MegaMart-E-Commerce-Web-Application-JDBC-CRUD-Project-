<%@ page import="java.util.*,com.model.ProductModel" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Page</title>
</head>
<body>

<h2>Add / Update Product</h2>

<form action="ProductController" method="post">

<input type="hidden" name="productId" value="<%=request.getAttribute("productId")==null?"":request.getAttribute("productId")%>">

Product Name:
<input type="text" name="name" value="<%=request.getAttribute("name")==null?"":request.getAttribute("name")%>" required>
<br><br>

Price:
<input type="text" name="price" value="<%=request.getAttribute("price")==null?"":request.getAttribute("price")%>" required>
<br><br>

Quantity:
<input type="text" name="quantity" value="<%=request.getAttribute("quantity")==null?"":request.getAttribute("quantity")%>" required>
<br><br>

<input type="submit" name="action" value="Add">
<input type="submit" name="action" value="Update">

</form>

<hr>

<h2>Product List</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Price</th>
<th>Quantity</th>
<th>Edit</th>
<th>Delete</th>
</tr>

<%
List<ProductModel> list = (List<ProductModel>)request.getAttribute("products");

if(list != null){
for(ProductModel p : list){
%>
<%
com.model.UserModel user =
(com.model.UserModel)session.getAttribute("user");

if(user==null || !"admin".equals(user.getRole())){
	response.sendRedirect("login.jsp");
}
%>

<tr>
<td><%=p.getProductId()%></td>
<td><%=p.getName()%></td>
<td><%=p.getPrice()%></td>
<td><%=p.getQuantity()%></td>

<td>
<a href="ProductController?action=edit&id=<%=p.getProductId()%>">Edit</a>
</td>

<td>
<a href="ProductController?action=delete&id=<%=p.getProductId()%>">Delete</a>
</td>

</tr>

<%
}
}
%>

</table>

</body>
</html>