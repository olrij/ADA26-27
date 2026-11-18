package com.entities;

import jakarta.persistence.Embeddable;

@Embeddable 
public class PkTitulo {

    String nombre;
    int annio;

    public PkTitulo(){
    }

    public PkTitulo(String nombre, int annio) {
        this.nombre = nombre;
        this.annio = annio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAnnio(int annio) {
        this.annio = annio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAnnio() {
        return annio;
    }
    

    
    


}
