<jsp:useBean scope="request" id="employeeBean" class="com.employee.beans.EmployeeBean"/>
<jsp:setProperty name="employeeBean" property="*"/>
<jsp:forward page="/updateEmployeeServlet"/>