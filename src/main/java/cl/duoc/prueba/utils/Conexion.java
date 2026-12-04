package cl.duoc.prueba.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private Connection connec;

    public Conexion() throws SQLException {
        String url = "jbdc:mysql://localhost:3306/database";
        String user = "root";
        String pass = "";
        connec= DriverManager.getConnection(url,user,pass);
    }
    public Connection getConnec() {return connec;}
}
