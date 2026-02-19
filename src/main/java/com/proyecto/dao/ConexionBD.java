package com.proyecto.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {

    private static ConexionBD instancia;
    private static Connection conexion;

    private static final String URL = "jdbc:sqlite:sistema_investigacion.db";

    private ConexionBD() {
        try {
            Class.forName("org.sqlite.JDBC");
            conexion = DriverManager.getConnection(URL);
            System.out.println("✅ ¡Conexión exitosa! Archivo SQLite listo.");

             crearTablas();           
            crearAdminPorDefecto();
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("❌ Error de conexión: " + e.getMessage());
        }
    }

    public static Connection getConnection() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return conexion;
    }

    public static ConexionBD getInstance() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    private void crearAdminPorDefecto() {
    String checkAdmin = "SELECT COUNT(*) FROM usuario WHERE rol = 'ADMIN'";
    String insertAdmin = "INSERT INTO usuario(nombre, username, password, rol) " +
        "VALUES('Administrador', 'admin', 'admin123', 'ADMIN');";

    try (Statement stmt = conexion.createStatement()) {

        java.sql.ResultSet rs = stmt.executeQuery(checkAdmin);
        if (rs.getInt(1) == 0) {
            stmt.execute(insertAdmin);
            System.out.println("✅ Admin por defecto creado.");
        }

    } catch (SQLException e) {
        System.err.println("Error creando admin: " + e.getMessage());
    }
}


    private void crearTablas() {
        String sqlUsuario = "CREATE TABLE IF NOT EXISTS usuario (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "username TEXT UNIQUE NOT NULL," +
                "password TEXT NOT NULL," +
                "rol TEXT NOT NULL" +
                ");";

        String sqlCaso = "CREATE TABLE IF NOT EXISTS caso (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT NOT NULL," +
                "descripcion TEXT," +
                "estado TEXT NOT NULL," +
                "fecha_creacion TEXT NOT NULL," +
                "usuario_id INTEGER," +
                "FOREIGN KEY (usuario_id) REFERENCES usuario(id)" +
                ");";

        String sqlHistorial = "CREATE TABLE IF NOT EXISTS historial_asignacion (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "caso_id INTEGER NOT NULL," +
                "usuario_id INTEGER NOT NULL," +
                "fecha_asignacion TEXT NOT NULL," +
                "FOREIGN KEY (caso_id) REFERENCES caso(id)," +
                "FOREIGN KEY (usuario_id) REFERENCES usuario(id)" +
                ");";


                try (Statement stmt = conexion.createStatement()) {
            stmt.execute(sqlUsuario);
            stmt.execute(sqlCaso);
            stmt.execute(sqlHistorial);
            System.out.println("✅ Tablas verificadas/creadas correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error creando tablas: " + e.getMessage());
        }
}
}