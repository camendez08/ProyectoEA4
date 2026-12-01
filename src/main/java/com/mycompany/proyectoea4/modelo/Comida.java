package com.mycompany.proyectoea4.modelo;

public class Comida extends Producto {

    private boolean vegetariana;

    public Comida(String nombre, double precio, boolean vegetariana) {
        super(nombre, precio);
        this.vegetariana = vegetariana;
    }

    public boolean isVegetariana() {
        return vegetariana;
    }

    @Override
    public String getDescripcion() {
        return "Comida: " + getNombre()
                + " - Precio: $" + getPrecio()
                + " - Vegetariana: " + (vegetariana ? "Sí" : "No");
    }
}
