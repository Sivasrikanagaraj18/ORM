<%@page import="java.util.List"%>
<%@page import="app.orm.mvc.model.Book"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Dashboard</title>
<style>
table {
	margin: auto;
	text-align: center;
}

table, th, td {
	border: 1px, solid black;
	border-collapse: collapse;
}

th, td {
	padding: 5px;
}

caption {
	margin-bottom: 10px;
	text-decoration: underline;
	color: green;
}
</style>
</head>
<body>
	<%
	List<Book> books = (List<Book>) request.getAttribute("books");
	if(books.size()==0){
		String addRequest = application.getContextPath()+"/openAddBookPage";
		
		out.print("<p>No books found. Add one to get started</p>");
		out.print("<p><a href=" + addRequest + ">Add Book</a></p>");
	}
	else{
		
	%>

	<table>
		<caption>Book Details</caption>
		<tr>
			<th>Id</th>
			<th>Name</th>
			<th>Price</th>
			<th>Copies</th>
			<th>Availability</th>
			<th>DOP</th>
			<th>Actions</th>

		</tr>

		<%
		for (Book book : books) {
		%>
		<tr>
			<td><%=book.getBookId()%></td>
			<td><%=book.getBookName()%></td>
			<td><%=book.getBookPrice()%></td>
			<td><%=book.getNoOfCopies()%></td>
			<td><%=book.isInStock() ? "Available" : "Not Available"%></td>
			<td><%=book.getDateOfPublication()%></td>
			<td>
				<a href="<%= application.getContextPath() %>/openUpdateBookPage?bookId=<%= book.getBookId() %>">Update</a> 
				<a href="<%= application.getContextPath() %>/book/delete/<%= book.getBookId() %>">Delete</a>
			</td>

		</tr>

		<%
		}
		%>

		<tr>
			<td colspan="7"><a href="<%= application.getContextPath() %>/openAddBookPage">Add Book</a></td>
		</tr>
	</table>
	<% }%>
	<%@include file="message.jsp" %>
</body>
</html>
