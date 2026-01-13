/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.palomafp.dam2.jrp.Dao.vo;

/**
 *
 * @author pitag
 */
public class Autor {

    private String nombre;
    private int identificador;
    private String urlAutor;

    public Autor() {

    }

    public Autor(String nombre, int identificador, String urlAutor) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.urlAutor = urlAutor;
    }

    public String getUrlAutor() {
        return urlAutor;
    }

    public void setUrlAutor(String urlAutor) {
        this.urlAutor = urlAutor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    

}
