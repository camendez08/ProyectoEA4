package com.mycompany.proyectoea4.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
public class ConexionBD {

    private String url;
    private String driver;
    private String usuario;
    private String password;

    public ConexionBD() {

        this.url = "jdbc:sqlserver://localhost\\SQLEXPRESS;"
                + "databaseName=ProyectoEA4;"
                + "encrypt=true;"
                + "trustServerCertificate=true;";

        this.driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";

        this.usuario = "Admin";
        this.password = "Clavebasededatosprueba*";
    }

    public String probarConexion() {

        try {

            Class.forName(driver);

            try (Connection conexion =
                    DriverManager.getConnection(url, usuario, password)) {

                return "Conexión exitosa a SQL Server.";
            }

        } catch (ClassNotFoundException e) {

            return "Error: no se encontró el driver JDBC de SQL Server. "
                    + e.getMessage();

        } catch (SQLException e) {

            return "Error de conexión a SQL Server: "
                    + e.getMessage();
        }
    }
    public String consultarProductos() {

    StringBuilder resultado = new StringBuilder();

    String consulta = "SELECT id, nombre, precio, tipo FROM Productos";

    try {

        Class.forName(driver);

        try (Connection conexion =
                     DriverManager.getConnection(url, usuario, password);

             Statement statement = conexion.createStatement();

             ResultSet rs = statement.executeQuery(consulta)) {

            resultado.append("PRODUCTOS REGISTRADOS\n");
            resultado.append("------------------------------\n");

            while (rs.next()) {

                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                String tipo = rs.getString("tipo");

                resultado.append("ID: ").append(id)
                        .append(" | ")
                        .append(nombre)
                        .append(" | $")
                        .append(String.format("%.2f", precio))
                        .append(" | ")
                        .append(tipo)
                        .append("\n");
            }

        }

    } catch (ClassNotFoundException e) {

        return "Error: no se encontró el driver JDBC. "
                + e.getMessage();

    } catch (SQLException e) {

        return "Error al consultar productos: "
                + e.getMessage();
    }

    return resultado.toString();
}
}