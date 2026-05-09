<%@page import="java.util.List"%>
<%@page import="com.jsp.library.entity.Student"%>
<%@page import="com.jsp.library.entity.Book"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
Book book = (Book) request.getAttribute("Book");
List<Student> list = (List<Student>)request.getAttribute("list");
%>

Book : <%= book.getName() %>
<form action="issueBook" method="post">
<input type="hidden" name="bookid" value="<%=book.getId()%>">
Select Students : <select name="studentid">
<%
for(Student student :list)
{
%>
<option value="<%= student.getId()%>"><%=student.getName()%></option>
<%
}
%>
</select><br>
<input type="submit" value="issue">
</form>
</body>
</html>