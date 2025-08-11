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


@WebServlet("/deleteCliente")
public class EliminarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        boolean eliminarCliente = false;
        String mensaje = null;

        String sql = "DELETE FROM persona WHERE cedula = ?;";

        String cedula = req.getParameter("cedulaEliminar");

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);
            int filas = ps.executeUpdate();

            if(filas > 0){
                eliminarCliente = true;
                mensaje = "El Cliente "+ cedula + " se ha eliminado con exito";
            }else{

                mensaje = "El Cliente "+ cedula + " no existe";
            }

        } catch (SQLException e) {
            e.printStackTrace();
            mensaje = "Error al eliminar el cliente" + e.getMessage();
        }
        req.setAttribute("eliminado", eliminarCliente);
        req.setAttribute("mensajeEliminado", mensaje);

        RequestDispatcher dispatcher = req.getRequestDispatcher("dashboard.jsp");
        dispatcher.forward(req, resp);
    }
}
