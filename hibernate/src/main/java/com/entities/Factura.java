package com.entities;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="factura")
public class Factura {
    
    @Id 
    @Column 
    int id;
    @Column 
    float cantidad;

    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST)
    @JoinColumn(name="deudor",referencedColumnName = "cod")
    Persona persona;

    public Factura(){

    }

    public Factura(int id, float cantidad) {
        this.id = id;
        this.cantidad = cantidad;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCantidad(float cantidad) {
        this.cantidad = cantidad;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public int getId() {
        return id;
    }

    public float getCantidad() {
        return cantidad;
    }

    public Persona getPersona() {
        return persona;
    }

    @Override
    public String toString() {
        return "Factura [id=" + id + ", cantidad=" + cantidad + "]";
    }

    


    


}
