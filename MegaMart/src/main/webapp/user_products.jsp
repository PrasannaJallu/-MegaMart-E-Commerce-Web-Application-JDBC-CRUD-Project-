<%@ page import="java.util.*,com.model.ProductModel"%>

<h2>Available Products</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Price</th>
<th>Quantity</th>
</tr>

<%
List<ProductModel> list =
(List<ProductModel>)request.getAttribute("products");

for(ProductModel p : list){
%>

<tr>
<td><%=p.getProductId()%></td>
<td><%=p.getName()%></td>
<td><%=p.getPrice()%></td>
<td><%=p.getQuantity()%></td>
</tr>

<% } %>

</table>

<br>

<a href="home.jsp">Back</a>
<a href="Logout">Logout</a>