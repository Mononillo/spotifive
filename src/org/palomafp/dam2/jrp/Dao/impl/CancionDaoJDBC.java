/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.palomafp.dam2.jrp.Dao.impl;

import GestorConfiguracion.GestorConfig;
import jaco.mp3.player.MP3Player;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.palomafp.dam2.jrp.Dao.IAutorDao;
import org.palomafp.dam2.jrp.Dao.ICancionDao;
import org.palomafp.dam2.jrp.Dao.vo.Cancion;

public class CancionDaoJDBC implements ICancionDao {

    private IAutorDao aDao = new AutorDaoJDBC();
    private MP3Player _mp3Player;
    private File archivoTemporal;

    @Override
    public List<Cancion> obtenerCanciones(int id) {
        List<Cancion> lista = new ArrayList<>();

        String sql = "SELECT * FROM Cancion WHERE id_autor = ?";

        try (Connection conexion = GestorConfig.crearConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cancion c = new Cancion(
                        rs.getString("nombre"),
                        rs.getString("url"), // URL del MP3
                        rs.getString("url_Foto"), // URL de la foto
                        aDao.obtenerAutorPorId(rs.getInt("id_autor"))
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
