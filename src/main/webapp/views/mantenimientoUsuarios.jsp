<%--
  Created by IntelliJ IDEA.
  User: SoledadPf
  Date: 15/10/2025
  Time: 19:52
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="edu.cibertec.jbc2laboratorio4.entity.UsuarioEntity" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>MANTENIMIENTO USUARIOS</h1>
        <table border="1">
            <thead>
                <tr>
                    <th>ID USUARIO</th>
                    <th>NOMBRES COMPLETOS</th>
                    <th>USER</th>
                    <th>ACCIONES</th>
                </tr>
            </thead>
            <%
            List<UsuarioEntity> listaPersonas =(List<UsuarioEntity>) request.getAttribute("listaPersonas");
            %>
            <tbody>
                <%
                    for(UsuarioEntity usuario:listaPersonas){
                %>
                <tr>
                    <td><%=usuario.getIdUsuario() %></td>
                    <td><%=usuario.getNombreCompleto()%></td>
                    <td><%=usuario.getUser()%></td>
                    <td>
                        <a href="eliminarUsuario?idUsuario=<%=usuario.getIdUsuario() %>">E</a> -
                        <a href="actualizarUsuario?idUsuario=<%=usuario.getIdUsuario() %>">A</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <label style="color: red">${msgError}</label>
        <label style="color: blue">${msgExito}</label>
        <h3><a href="formularioUsuario">Nuevo Usuario</a></h3>
    </body>
</html>
