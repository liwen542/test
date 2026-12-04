package cl.duoc.prueba.utils;

import java.sql.Connection;

public class Conexion {
    private Connection connec;

    public Conexion() {
        String url = "jbdc:mysql://localhost:3306/database";
        String user = "root";
        String pass = "aaaa";
   
    }
}
