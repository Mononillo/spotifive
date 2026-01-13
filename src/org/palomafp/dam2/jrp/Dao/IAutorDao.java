/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.palomafp.dam2.jrp.Dao;
import java.util.List;
import org.palomafp.dam2.jrp.Dao.vo.Autor;
/**
 *
 * @author pitag
 */
public interface IAutorDao {

    Autor obtenerAutorPorId(int id);
    List<Autor> cargarAutores();

}
