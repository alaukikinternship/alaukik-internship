<jsp:useBean id="loginBean" class="com.employee.beans.LoginBean" scope="request"/>
<jsp:setProperty name="loginBean" property="*"/>
<jsp:forward page="/loginServlet"/>