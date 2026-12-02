package com.mycompany.proyectoea4.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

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
}