<%@page import="com.jsp.library.entity.Book"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h2><a href="addBookpage">ADD BOOK</a></h2>
   <h2><a href="addStudentpage">ADD STUDENT</a></h2>
   <h2><a href="issuedetails">VIEW ISSUE DETAILS</a></h2>
</body>

<% List<Book> list = (List<Book> ) request.getAttribute("list"); %>

<table border="2px">
<tr>
<th>NAME</th>
<th>AUTHOR</th>
<th>AVAILABLE COPIES</th>
<th>ISSUE BOOKS</th>
</tr>

<%
for(Book book : list){
%>
<tr>
<td><%= book.getName()%></td>
<td><%= book.getAuthor()%></td>
<td><%= book.getAvailabaleCopies()%></td>
<td><a href="issuePage?id=<%=book.getId()%>">issue</a></td>
</tr>
<%
}
%>
</table>

</html>