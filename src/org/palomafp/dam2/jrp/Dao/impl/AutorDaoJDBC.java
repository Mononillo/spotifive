/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.palomafp.dam2.jrp.Dao.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.palomafp.dam2.jrp.Dao.IAutorDao;
import org.palomafp.dam2.jrp.Dao.vo.Autor;

/**
 *
 * @author pitag
 */
public class AutorDaoJDBC implements IAutorDao{

    @Override
    public Autor obtenerAutorPorId(int id) {
        Autor a = new Autor();
        String sql = """
                     SELECT * FROM Autor WHERE id = ?
                     """;
        try(Connection conexion = GestorConfiguracion.GestorConfig.crearConexion();
            PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                a.setIdentificador(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setUrlAutor(rs.getString("imagen"));
                return a;
            }
            
        } catch (SQLException ex) {
            ex.getStackTrace();
        }
        
        
        return null;
    }

    @Override
    public List<Autor> cargarAutores() {
        List<Autor> autores = new ArrayList<>();
        
        String sql = """
                     SELECT * FROM Autor 
                     """;
        try(Connection conexion = GestorConfiguracion.GestorConfig.crearConexion();
            PreparedStatement ps = conexion.prepareStatement(sql)){
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Autor a = new Autor();
                a.setIdentificador(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setUrlAutor(rs.getString("imagen"));
                autores.add(a);
            }
            return autores;
        } catch (SQLException ex) {
            ex.getStackTrace();
        }
        
        
        return null;
    }
    
}
