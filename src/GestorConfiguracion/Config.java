/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestorConfiguracion;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 *
 * @author pitag
 */
public class Config {

    private static Properties prop = new Properties();
    private static final String RUTA_CONFIG = "config/conf.properties";

    static {
        try (FileInputStream fis = new FileInputStream(RUTA_CONFIG)) {
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error al cargar conf.properties");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

}
