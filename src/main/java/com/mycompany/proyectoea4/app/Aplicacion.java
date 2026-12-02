package com.mycompany.proyectoea4.app;

import com.mycompany.proyectoea4.logica.CalculadoraDescuento;
import com.mycompany.proyectoea4.logica.ReglaDescuento;
import com.mycompany.proyectoea4.persistencia.ConexionBD;
import com.mycompany.proyectoea4.vista.VentanaDescuento;

import javax.swing.SwingUtilities;

public class Aplicacion {

    public static void main(String[] args) {

        // Regla de descuento implementada mediante expresión lambda
        ReglaDescuento reglaDescuento = monto ->
                monto > 10 ? monto * 0.85 : monto;

        CalculadoraDescuento calculadora =
                new CalculadoraDescuento(reglaDescuento);

        // Conexión y consulta JDBC
        ConexionBD conexionBD = new ConexionBD();

        String mensajeConexion = conexionBD.probarConexion();
        String productos = conexionBD.consultarProductos();

        // Iniciar interfaz gráfica
        SwingUtilities.invokeLater(() -> {

            VentanaDescuento ventana =
                    new VentanaDescuento(calculadora);

            ventana.setVisible(true);

            ventana.mostrarMensaje(
                    mensajeConexion
                    + "\n\n"
                    + productos
            );
        });
    }
}