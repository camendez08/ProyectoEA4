package com.mycompany.proyectoea4.modelo;

public class Bebida extends Producto {

    private int volumenMl;

    public Bebida(String nombre, double precio, int volumenMl) {
        super(nombre, precio);
        this.volumenMl = volumenMl;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    @Override
    public String getDescripcion() {
        return "Bebida: " + getNombre()
                + " - Precio: $" + getPrecio()
                + " - Volumen: " + volumenMl + " ml";
    }
}