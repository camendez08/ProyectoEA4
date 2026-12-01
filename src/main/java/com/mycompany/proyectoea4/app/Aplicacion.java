package com.mycompany.proyectoea4.app;

import com.mycompany.proyectoea4.logica.CalculadoraDescuento;
import com.mycompany.proyectoea4.logica.ReglaDescuento;
import com.mycompany.proyectoea4.persistencia.ConexionBD;
import com.mycompany.proyectoea4.vista.VentanaDescuento;

import javax.swing.SwingUtilities;

public class Aplicacion {

    public static void main(String[] args) {

        ReglaDescuento reglaDescuento = monto ->
                monto > 10 ? monto * 0.85 : monto;

        CalculadoraDescuento calculadora =
                new CalculadoraDescuento(reglaDescuento);

        ConexionBD conexionBD = new ConexionBD();
        String mensajeConexion = conexionBD.probarConexion();

        SwingUtilities.invokeLater(() -> {

            VentanaDescuento ventana =
                    new VentanaDescuento(calculadora);

            ventana.setVisible(true);
            ventana.mostrarMensaje(mensajeConexion);
        });
    }
}