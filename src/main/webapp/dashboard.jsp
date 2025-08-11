<%@ page import="com.github.andresortizjdk.modelo.Cliente" %>
<%@ page import="java.util.List" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <link rel="stylesheet" href="css/dashboard.css">
</head>
<body>
<div class="dashboard">
    <aside class="sidebar">
        <h2>Panel Administrativo</h2>
        <nav>
            <ul>
                <li><a href="#listar">Listar Clientes</a></li>
                <li><a href="#buscar">Buscar</a></li>
                <li><a href="#crear">Crear </a></li>
                <li><a href="#editar">Editar</a></li>
                <li><a href="#eliminar">Eliminar</a></li>
                <form method="get" action="${pageContext.request.contextPath}/cerrarSesion">
                    <button id="btn">Cerrar sesión</button>
                </form>

            </ul>
        </nav>
    </aside>

    <main class="main-content">
        <section id="listar">
            <h1>Listar Clientes</h1>
            <p>Aquí podras ver los clientes que existen</p><br>

            <% List<Cliente> lista = (List<Cliente>) request.getAttribute("lista"); %>

            <% if (lista == null) { %>

            <form method="get" action="${pageContext.request.contextPath}/listarClientes">
                <button type="submit">Mostrar</button>
            </form>
            <% } else if (!lista.isEmpty()) { %>

            <button type="button" id="toggleBtn" onclick="toggleClientes()">Ocultar</button>

            <div id="bloque-clientes">
                <% for (Cliente u : lista) { %>
                <div class="cliente-card">
                    <h1 style="font-size: 18px; color: tomato;"><%= u.getNombre() + " " + u.getApellido() %>
                    </h1>
                    <h3>Información:</h3>
                    <p>
                        ✦ Cédula: <%= u.getCedula() %> <br>
                        ✦ Correo: <%= u.getCorreo() %> <br>
                        ✦ Teléfono: <%= u.getTelefono() %> <br>
                        ✦ Fecha de Nacimiento: <%= u.getFecha_nacimiento() %> <br>
                    </p>
                </div>
                <% } %>
            </div>

            <% } %>
        </section>
        <div class="acciones">
            <section id="buscar">
                <h1>Busca a los Clientes por #Cédula</h1>
                <p>Digita la cédula del cliente a <strong>buscar</strong></p><br>

                <% Cliente cliente = (Cliente) request.getAttribute("cliente"); %>


                <% if (cliente != null) { %>
                <button type="button" class="btn-top" id="toggleBtn-buscar" onclick="toggleBusqueda()">Ocultar</button>

                <button type="button" class="btn-top"
                        onclick="window.location.href='${pageContext.request.contextPath}/dashboard.jsp#buscar'">
                    Buscar otra persona
                </button>
                <% } %>


                <div class="inner-buscar" style="<%= (cliente == null ? "" : "display:block;") %>">
                    <% if (cliente == null) { %>

                    <form method="get" action="${pageContext.request.contextPath}/buscarClientes">
                        <label>
                            Cédula:
                            <input type="text" name="cedulabuscar" required>
                        </label>
                        <button class="btn-left" type="submit">Buscar</button>
                    </form>
                    <% } else { %>

                    <div class="bloque-busqueda">
                        <div class="cliente-card">
                            <% if (cliente.getNombre().equalsIgnoreCase("No existe404")) {%>
                            <h1 style="font-size:18px;color:tomato;">
                                La cedula: <%= cliente.getCedula()%> NO existe en la base de datos!
                            </h1>

                            <%
                            } else {
                            %>
                            <h1 style="font-size:18px;color:tomato;">
                                <%= cliente.getNombre() + " " + cliente.getApellido() %>
                            </h1>
                            <h3>Información:</h3>
                            <p>
                                ✦ Cédula: <%= cliente.getCedula() %> <br>
                                ✦ Correo: <%= cliente.getCorreo() %> <br>
                                ✦ Teléfono: <%= cliente.getTelefono() %> <br>
                                ✦ Fecha de Nacimiento: <%= cliente.getFecha_nacimiento() %> <br>
                            </p>
                            <%
                                }
                            %>
                        </div>
                    </div>
                    <% } %>
                </div>
            </section>


            <section id="crear">
                <form method="POST" action="${pageContext.request.contextPath}/crearCliente">
                    <h1>Crea a nuevos Clientes</h1>
                    <p>Digita los datos del cliente a <strong>crear</strong></p><br>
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
                    <button type="submit" class="btn-top">Crear</button>
                </form>


                <%
                    Boolean creado = (Boolean) request.getAttribute("clientecreado");
                    String mensaje = (String) request.getAttribute("mensajeCrear");
                %>

                <% if (mensaje != null) { %>
                <p style="color:<%= Boolean.TRUE.equals(creado) ? "limegreen" : "tomato" %>;"
                   class="dato">
                    <%= mensaje %>
                </p>
                <% } %>

            </section>


            <section id="editar">
                <h1>Edita la informacion de los clientes</h1>
                <p>Digita la cedula del cliente a <strong>editar</strong></p><br>

                <%
                    String exito = request.getParameter("exito");
                    String error = request.getParameter("error");
                %>

                <% if ("true".equals(exito)) { %>
                <div class="mensaje-exito">
                    El cliente fue actualizado correctamente.
                </div>
                <% } else if ("true".equals(error)) { %>
                <div class="mensaje-error">
                    Ocurrió un error al actualizar el cliente. Intenta de nuevo.
                </div>
                <% } %>

                <% Cliente cliente2 = (Cliente) request.getAttribute("clienteSeleccionado"); %>

                <% if (cliente2 != null) { %>
                <button type="button" class="btn-top" id="toggleBtn-eliminar" onclick="toggleEliminar()">Ocultar
                </button>

                <button type="button" class="btn-top"
                        onclick="window.location.href='${pageContext.request.contextPath}/dashboard.jsp#editar'">
                    Otra persona
                </button>
                <% } %>

                <div class="inner-eliminar" style="<%= (cliente2 == null ? "" : "display:block;") %>">
                        <% if (cliente2 == null) { %>

                    <form method="get" action="${pageContext.request.contextPath}/editarCliente">
                        <label>
                            Cedula:
                            <input type="text" name="clienteEditar" required>
                        </label>
                        <button type="submit" class="btn-left">Seleccionar</button>
                    </form>
                        <% } else { %>

                    <div class="bloque-busqueda">
                        <div class="cliente-card">
                            <% if (cliente2.getNombre().equalsIgnoreCase("No existe404")) {%>
                            <h1 style="font-size:18px;color:tomato;">
                                La cedula: <%= cliente2.getCedula()%> NO existe en la base de datos!
                            </h1>

                            <%
                            } else {
                            %>
                            <h1 style="font-size:18px;color:tomato;">
                                <%= cliente2.getNombre() + " " + cliente2.getApellido() %>
                            </h1>
                            <h3>Información:</h3>
                            <p>
                                ✦ Cédula: <%= cliente2.getCedula() %> <br>
                                ✦ Correo: <%= cliente2.getCorreo() %> <br>
                                ✦ Teléfono: <%= cliente2.getTelefono() %> <br>
                                ✦ Fecha de Nacimiento: <%=cliente2.getFecha_nacimiento()%> <br>
                            </p>

                            <br>

                            <form method="post" action="${pageContext.request.contextPath}/editarCliente">
                                <label for="campo">Selecciona el dato a cambiar:</label><br>
                                <br>
                                <select name="campo" id="campo" onchange="mostrarInput()" required>
                                    <option value="">-- Seleccionar --</option>
                                    <option value="nombre">Nombre</option>
                                    <option value="apellido">Apellido</option>
                                    <option value="correo">Correo</option>
                                    <option value="telefono">Teléfono</option>
                                    <option value="fecha_nacimiento">Fecha de Nacimiento</option>
                                    <option value="cedula">Cédula</option>
                                </select><br><br>

                                <div id="inputContainer" style="display: none;">
                                    <label for="nuevoValor">Nuevo valor:</label>
                                    <input type="text" name="nuevoValor" id="nuevoValor">
                                </div>


                                <input type="hidden" name="cedulaCliente" value="<%= cliente2.getCedula() %>">

                                <br>
                                <button type="submit" class="btn-left">Actualizar</button>
                            </form>

                            <%
                                }
                            %>
                        </div>
                    </div>
                        <% } %>
            </section>


            <section id="eliminar">
                <h1>Elimina a los clientes</h1>
                <p>Digita la cedula del cliente a <strong>eliminar</strong></p><br>
                <form method="POST" action="${pageContext.request.contextPath}/deleteCliente">
                    <label>
                        Cedula:
                        <input type="text" name="cedulaEliminar" required>
                    </label>
                    <button type="submit" class="btn-left">Eliminar</button>
                </form>
                <%
                    Boolean eliminado = (Boolean) request.getAttribute("eliminado");
                    String mensajeEliminado = (String) request.getAttribute("mensajeEliminado");
                %>

                <% if (mensajeEliminado != null) { %>
                <p style=" margin-top: 10px; color:<%= Boolean.TRUE.equals(eliminado) ? "limegreen" : "tomato" %>;"
                   class="dato">
                    <%= mensajeEliminado %>
                </p>
                <% } %>

            </section>
        </div>
    </main>
</div>

<script src="JavaScript/scripts.js"></script>
</body>
</html>

