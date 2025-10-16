<%--
  Created by IntelliJ IDEA.
  User: SoledadPf
  Date: 15/10/2025
  Time: 18:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>LOGIN</title>
    </head>
    <body>
        <form action="login" method="post">
            <label>USER</label><input type="text" name="user" id="user"><br>
            <label>PASSWORD</label><input type="password" name="password" id="password"><br>
            <input type="submit" value="INGRESAR">
        </form>
        <label>${msgError}</label>
    </body>
</html>
