package com.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity 
@Table(name="titulo")

public class Titulo {

    @EmbeddedId 
    PkTitulo pk;

    String descripcion;

    @ManyToMany (mappedBy = "titulos")
    List<Persona> personas=new ArrayList<>();

    public Titulo(){


    }

    

    public Titulo(PkTitulo pk, String descripcion) {
        this.pk = pk;
        this.descripcion = descripcion;
    }



    public void setPk(PkTitulo pk) {
        this.pk = pk;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPersonas(List<Persona> personas) {
        this.personas = personas;
    }

    public PkTitulo getPk() {
        return pk;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    @Override
    public String toString() {
        return "Titulo [pk=" + pk + ", descripcion=" + descripcion + "]";
    }

    

    
    



}
