package com.github.andresortizjdk.controlador;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

import com.github.andresortizjdk.util.Conexion;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/registrarse")
public class inicioServlet extends HttpServlet {

    @Override
    public void init() {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        boolean usuariocreado = false;

        String sqlPersona = "INSERT INTO persona (cedula, nombre, apellido, correo, telefono) VALUES (?, ?, ?, ?, ?);";
        String sqlCliente = "INSERT INTO cliente (id_persona, fecha_nacimiento) VALUES (?, ?);";

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String cedula = req.getParameter("cedula");
        LocalDate fecha_nacimiento = LocalDate.parse(req.getParameter("fecha"));
        String telefono = req.getParameter("telefono");
        String correo = req.getParameter("correo");

        try (Connection con = Conexion.conectarTry();
             PreparedStatement ps1 = con.prepareStatement(sqlPersona, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement ps2 = con.prepareStatement(sqlCliente)) {

            ps1.setString(1, cedula);
            ps1.setString(2, nombre);
            ps1.setString(3, apellido);
            ps1.setString(4, correo);
            ps1.setString(5, telefono);
            int filas = ps1.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps1.getGeneratedKeys()) {  // <-- Aquí está la mejora
                    if (rs.next()) {
                        int idPersona = rs.getInt(1);
                        ps2.setInt(1, idPersona);
                        ps2.setDate(2, Date.valueOf(fecha_nacimiento));
                        ps2.executeUpdate();
                        usuariocreado = true;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        req.setAttribute("usuariocreado", usuariocreado);
        req.setAttribute("nombreusuario", nombre);
        RequestDispatcher dispatcher = req.getRequestDispatcher("confirmacion.jsp");
        dispatcher.forward(req, resp);

    }
}