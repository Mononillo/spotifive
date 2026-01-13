/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.palomafp.dam2.jrp.Dao.vo;

/**
 *
 * @author pitag
 */
public class Cancion {

    private String nombre;
    private String url;
    private String urlFoto;
    private Autor autor;

    public Cancion() {
    }

    public Cancion(String nombre, String url, String urlFoto, Autor autor) {
        this.nombre = nombre;
        this.url = url;
        this.urlFoto = urlFoto;
        this.autor = autor;
    }
    
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUrlFoto() {
        return urlFoto;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

}
