package com.github.andresortizjdk.controlador;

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
import java.time.format.DateTimeParseException;

@WebServlet("/crearCliente")
public class crearUsuarioSV extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        boolean crearcliente = false;
        String mensaje = null;

        String sqlPersona = "INSERT INTO persona (cedula, nombre, apellido, correo, telefono) VALUES (?, ?, ?, ?, ?);";
        String sqlCliente = "INSERT INTO cliente (id_persona, fecha_nacimiento) VALUES (?, ?);";

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String cedula = req.getParameter("cedula");
        LocalDate fecha_nacimiento;
        try {
            fecha_nacimiento = LocalDate.parse(req.getParameter("fecha"));
        } catch (DateTimeParseException e) {
            fecha_nacimiento = null;
            mensaje = "Formato de fecha inválido.";
        }
        String telefono = req.getParameter("telefono");
        String correo = req.getParameter("correo");

        if (mensaje == null) {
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
                    try (ResultSet rs = ps1.getGeneratedKeys()) {
                        if (rs.next()) {
                            int idPersona = rs.getInt(1);
                            ps2.setInt(1, idPersona);
                            ps2.setDate(2, Date.valueOf(fecha_nacimiento));
                            ps2.executeUpdate();
                            crearcliente = true;
                            mensaje = "Cliente creado con éxito.";
                        } else {
                            mensaje = "No se pudo obtener el ID generado.";
                        }
                    }
                } else {
                    mensaje = "No se insertó ninguna fila en persona.";
                }

            } catch (SQLException e) {
                crearcliente = false;
                mensaje = "Error al crear cliente: " + e.getMessage();
                e.printStackTrace();
            }
        }

        req.setAttribute("clientecreado", crearcliente);
        req.setAttribute("nombrecliente", nombre);
        req.setAttribute("mensajeCrear", mensaje);

        RequestDispatcher dispatcher = req.getRequestDispatcher("dashboard.jsp");
        dispatcher.forward(req, resp);

    }
}