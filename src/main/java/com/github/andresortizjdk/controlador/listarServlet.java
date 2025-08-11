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
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


@WebServlet("/listarClientes")
public class listarServlet extends HttpServlet {


    @Override
    public void init() {

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT p.cedula, p.nombre, p.apellido, p.correo, p.telefono, c.fecha_nacimiento FROM persona p JOIN cliente c ON c.id_persona = p.id_persona";
        try (Connection con = Conexion.conectarTry(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cliente(rs.getString("cedula"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_nacimiento").toLocalDate()
                ));
            }
            req.setAttribute("lista", lista );
            RequestDispatcher dispatcher = req.getRequestDispatcher("dashboard.jsp");
            dispatcher.forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
