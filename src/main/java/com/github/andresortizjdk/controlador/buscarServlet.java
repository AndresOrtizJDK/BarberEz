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


@WebServlet("/buscarClientes")
public class buscarServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String sql = "SELECT p.cedula, p.nombre, p.apellido, p.correo, p.telefono, c.fecha_nacimiento "
                + "FROM persona p JOIN cliente c ON c.id_persona = p.id_persona "
                + "WHERE p.cedula = ?";

        String numeroDocumento = req.getParameter("cedulabuscar");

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
        Cliente cliente = new Cliente(cedula, nombre, apellido, correo, telefono, fecha_nacimiento);
        req.setAttribute("cliente", cliente);
        RequestDispatcher dispatcher = req.getRequestDispatcher("dashboard.jsp");
        dispatcher.forward(req, resp);
    }

}

