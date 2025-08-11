package com.github.andresortizjdk.controlador;

import com.github.andresortizjdk.modelo.Cliente;
import com.github.andresortizjdk.util.Conexion;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

@WebServlet("/editarCliente")
public class EditarServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String campo = request.getParameter("campo");
        String nuevoValor = request.getParameter("nuevoValor");
        String cedula = request.getParameter("cedulaCliente");

        if (campo == null || nuevoValor == null || cedula == null || campo.isEmpty() || nuevoValor.isEmpty() || cedula.isEmpty()) {
            response.sendRedirect("dashboard.jsp?error=true#editar");
            return;
        }

        boolean esFecha = campo.equals("fecha_nacimiento");
        String sql;

        if (esFecha) {
            sql = "UPDATE cliente c JOIN persona p ON c.id_persona = p.id_persona SET c.fecha_nacimiento = ? WHERE p.cedula = ?;";
        } else {
            sql = "UPDATE persona SET " + campo + " = ? WHERE cedula = ?";
        }

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (esFecha) {
                ps.setDate(1, Date.valueOf(nuevoValor));
            } else {
                ps.setString(1, nuevoValor);
            }
            ps.setString(2, cedula);

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                response.sendRedirect("dashboard.jsp?exito=true#editar");
            } else {
                response.sendRedirect("dashboard.jsp?error=true#editar");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?error=true#editar");
        }

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String sql = "SELECT p.cedula, p.nombre, p.apellido, p.correo, p.telefono, c.fecha_nacimiento "
                + "FROM persona p JOIN cliente c ON c.id_persona = p.id_persona "
                + "WHERE p.cedula = ?";

        String numeroDocumento = req.getParameter("clienteEditar");

        String cedula = "";
        String nombre = "";
        String apellido = "";
        String correo = "";
        String telefono = "";
        LocalDate fecha_nacimiento = null;
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numeroDocumento);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cedula = rs.getString("cedula");
                    nombre = rs.getString("nombre");
                    apellido = rs.getString("apellido");
                    correo = rs.getString("correo");
                    telefono = rs.getString("telefono");
                    fecha_nacimiento = rs.getDate("fecha_nacimiento").toLocalDate();

                } else {
                    cedula = "No existe";
                    nombre = "No existe404";
                    apellido = "No existe";
                    correo = "No existe";
                    telefono = "No existe";
                    fecha_nacimiento = null;
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        Cliente cliente2 = new Cliente(cedula, nombre, apellido, correo, telefono, fecha_nacimiento);
        req.setAttribute("clienteSeleccionado", cliente2);
        RequestDispatcher dispatcher = req.getRequestDispatcher("dashboard.jsp");
        dispatcher.forward(req, resp);
    }
}
