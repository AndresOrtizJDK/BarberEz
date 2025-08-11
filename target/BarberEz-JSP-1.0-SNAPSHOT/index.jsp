<%@ page import="com.github.andresortizjdk.util.Conexion" %><%--
  Created by IntelliJ IDEA.
  User: andre
  Date: 14/07/2025
  Time: 7:20 p. m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>BarberEz - Regístrate</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container colordarkblue">


    <form  id="Formulario" method="POST" action="registrarse">
        <h1>Regístrate</h1>
        <label for="cedula">Cedula:</label>
        <input type="text" name="cedula" required>
        <br>
        <label for="nombre">Nombres:</label>
        <input type="text" name="nombre" required>
        <br>
        <label for="apellido">Apellidos:</label>
        <input type="text" name="apellido" required>
        <br>
        <label for="fecha">Fecha de Nacimiento:</label>
        <input type="date" name="fecha" required>
        <br>
        <label for="email">Correo Electronico:</label>
        <input type="email" name="correo" required>
        <br>
        <label for="telefono">#Celular:</label>
        <input type="tel" name="telefono" required>
        <br>
        <p>Si ya tienes cuenta dale click aqui <a href="inicioSesion.jsp">Iniciar Sesion</a></p>
        <button type="submit">Registrarse</button>
    </form>
</div>

</body>

</html>
