/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestorConfiguracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author pitag
 */
public class GestorConfig {

    private GestorConfig() {
    }

    public static Connection crearConexion() {

        try {
            String url = "jdbc:mysql://localhost/freedb_Canciones?user=root&password=";

            return DriverManager.getConnection(url);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }

}
