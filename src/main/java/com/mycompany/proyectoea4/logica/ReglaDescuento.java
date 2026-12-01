package com.mycompany.proyectoea4.logica;

@FunctionalInterface
public interface ReglaDescuento {

    double aplicar(double monto);
}