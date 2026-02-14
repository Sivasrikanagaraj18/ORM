<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<p>
	<%
		String message=(String)request.getAttribute("message");
		if(message!=null){
			out.print("<span style='color:green; font-weight:bold'>"+message+"</span>");
		}
	%>
</p>
