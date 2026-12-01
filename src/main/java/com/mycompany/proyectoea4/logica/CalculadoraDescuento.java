package com.mycompany.proyectoea4.logica;

public class CalculadoraDescuento {

    private ReglaDescuento regla;

    public CalculadoraDescuento(ReglaDescuento regla) {
        this.regla = regla;
    }

    public double calcularTotal(double monto) {
        return regla.aplicar(monto);
    }
}