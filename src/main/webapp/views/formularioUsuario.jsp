<%--
  Created by IntelliJ IDEA.
  User: SoledadPf
  Date: 15/10/2025
  Time: 19:51
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="mvc" uri="http://www.springframework.org/tags/form"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Nuevo Usuario</h1>
        <mvc:form action="registrarUsuario" method="post" modelAttribute="usuarioBean">
            <table>
                <tr>
                    <td>
                        <mvc:label path="nombreCompleto">Nombre Completo</mvc:label>
                    </td>
                    <td>
                        <mvc:input type="text" path="nombreCompleto"/>
                        <mvc:errors  path="nombreCompleto" cssStyle="color:red"/>
                    </td>
                </tr>
                <tr>
                    <td>
                        <mvc:label path="user">User</mvc:label>
                    </td>
                    <td>
                        <mvc:input type="text" path="user"/>
                        <mvc:errors  path="user" cssStyle="color:red"/>
                    </td>
                </tr>
                <tr>
                    <td>
                        <mvc:label path="password">Password</mvc:label>
                    </td>
                    <td>
                        <mvc:input type="password" path="password"/>
                        <mvc:errors  path="password" cssStyle="color:red"/>
                    </td>
                </tr>
                <tr>
                    <td colspan="2">
                        <input type="submit" value="GRABAR" />
                    </td>
                </tr>
            </table>
            <div>
                <label style="color: red">${msgError}</label>
            </div>
        </mvc:form>
    </body>
</html>
