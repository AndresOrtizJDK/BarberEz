<%@ page import="com.github.andresortizjdk.util.Conexion" %>
<%@ page import="java.sql.Connection" %><%--
  Created by IntelliJ IDEA.
  User: andre
  Date: 20/07/2025
  Time: 8:30 p. m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>


<head>
    <title>BarberEz - Inicio Sesion</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container colordarkblue">
    <form id="Formulario" method="POST" action="${pageContext.request.contextPath}/login">
        <h1>Inicio Sesion</h1>
        <label for="correo">Correo Electronico:</label>
        <input type="text" name="correo" required>
        <br>
        <label for="cedula">Contraseña:</label>
        <input type="password" name="cedula" required>
        <br>

        <% if (request.getAttribute("loginError") != null) { %>
        <p style="color: tomato;" class="dato"><%= request.getAttribute("loginError") %>
        </p>
        <% } %>

        <p>Si <strong>NO</strong> tienes cuenta dale click aqui <a href="index.jsp">Regístrate</a><br>
            <small class="dato">en este ejemplo, la contraseña es tu cedula</small></p>
        <button type="submit">Iniciar Sesion</button>
    </form>
</div>

</body>

</html>
