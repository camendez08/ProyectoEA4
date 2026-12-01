package com.mycompany.proyectoea4.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private String url;
    private String driver;

    public ConexionBD() {

        this.url = "jdbc:sqlserver://localhost\\SQLEXPRESS;"
                + "databaseName=ProyectoEA4;"
                + "encrypt=true;"
                + "trustServerCertificate=true;"
                + "integratedSecurity=true;";

        this.driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    }

    public String probarConexion() {

        try {

            // Cargar el driver JDBC de SQL Server
            Class.forName(driver);

            // try-with-resources cierra automáticamente la conexión
            try (Connection conexion = DriverManager.getConnection(url)) {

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