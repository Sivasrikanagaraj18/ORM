<%@page import="java.util.List"%>
<%@page import="app.orm.mvc.model.Book"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Book Page</title>
</head>
<body>

	<%
		Book book=(Book)request.getAttribute("book");
		out.print(book);
	%>
	
	<form action="<%= application.getContextPath() %>/book/update" method="post">
		<input type="text" name="bookId" readonly="readonly" value="<%= book.getBookId() %>"/><br/>
		<input type="text" name="bookName" value="<%= book.getBookName() %>" placeholder="Enter book name"/><br/>
		<input type="text" name="bookPrice" value="<%= book.getBookPrice() %>" placeholder="Enter book price"/><br/>
		<input type="text" name="noOfCopies" value="<%= book.getNoOfCopies() %>" placeholder="Enter no. of copies"/><br/>
		DOP:<input type="date" name="dateOfPublication" value="<%= book.getDateOfPublication() %>" placeholder="Enter DOP"/><br/>
		<input type="submit" value="Submit" />
	
	</form>
	
</body>
</html>
