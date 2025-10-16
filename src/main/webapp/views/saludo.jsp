<%--
  Created by IntelliJ IDEA.
  User: SoledadPf
  Date: 15/10/2025
  Time: 18:49
  To change this template use File | Settings | File Templates.
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pagina de inicio</title>
    </head>
    <body>
        <h1>Bienvenido</h1>
        <h1>${nombre}</h1>
        <h1>${p.nombres} ${p.apellidos} de ${p.edad}</h1>
        <%=session.getId()  %>
    </body>
</html>
