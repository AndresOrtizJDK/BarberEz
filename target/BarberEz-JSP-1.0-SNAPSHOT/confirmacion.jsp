<%--
  Created by IntelliJ IDEA.
  User: andre
  Date: 22/07/2025
  Time: 10:51 a. m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    boolean creado = (boolean) request.getAttribute("usuariocreado");
    String nombre = (String) request.getAttribute("nombreusuario");
%>
<html>
<head>
    <title><%=(creado ? "¡Bienvenido!" : "Ups! Hubo un problema")%>
    </title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    if (creado) {
%>
<div class="container colordarkblue">
    <form action="inicioSesion.jsp">
        <h2>¡Bienvenido! </h2>
        <p>Hola <strong><%= nombre %></strong>, tú cuenta ha sido creada exitosamente!</p>
        <button type="submit">Iniciar Sesion</button>
    </form>
</div>
<%
} else {
%>
<div class="container colordarkblue">
    <form action="index.jsp">
        <h2>¡Ups! Hubo un problema!</h2>
        <p> Ocurrió un error al momento de crea tu cuenta.<br>
        Vuelve a intentarlo, verifica los datos!</p>
        <button type="submit">Volver a intentarlo</button>
    </form>
</div>

<%
    }
%>
</body>
</html>
