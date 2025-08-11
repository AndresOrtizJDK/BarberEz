package com.github.andresortizjdk.controlador;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;
import java.sql.*;


import com.github.andresortizjdk.util.Conexion;


@WebServlet("/login")
public class loginServlet extends HttpServlet {

    @Override
    public void init() {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String sqlPersona = "SELECT * FROM persona p JOIN cliente c ON c.id_persona = p.id_persona WHERE correo = ? and cedula = ?;";

        String correo = req.getParameter("correo");
        String cedula = req.getParameter("cedula");

        try (Connection con = Conexion.conectarTry();
             PreparedStatement ps = con.prepareStatement(sqlPersona)) {

            ps.setString(1, correo);
            ps.setString(2, cedula);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                HttpSession session = req.getSession();
                session.setAttribute("usuario", correo);
                resp.sendRedirect("dashboard.jsp");
            } else {
                req.setAttribute("loginError", "Credenciales inválidas");
                RequestDispatcher dispatcher = req.getRequestDispatcher("inicioSesion.jsp");
                dispatcher.forward(req, resp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }



    }
}