<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="tm"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Help Example</title>
</head>
<body>
<h1>Name: ${name}</h1>
<h1>RollNumber: ${rollNumber}</h1>

<tm:forEach var="item" items="${f}">

<h1>${item}</h1>

</tm:forEach> 


</body>
</html>