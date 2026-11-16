package com.entities;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name="persona")
public class Persona {

    @Id 
    @Column(length = 9)
    String DNI;
    @Column
    String nombre;
    @Column
    float sueldo;
    @Column
    Date f_nac;

    public Persona(){

    }

    public Persona(String dNI, String nombre, float suedo, Date f_nac) {
        DNI = dNI;
        this.nombre = nombre;
        this.sueldo = suedo;
        this.f_nac = f_nac;
    }

    public void setDNI(String dNI) {
        DNI = dNI;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSueldo(float suedo) {
        this.sueldo = suedo;
    }

    public void setF_nac(Date f_nac) {
        this.f_nac = f_nac;
    }

    public String getDNI() {
        return DNI;
    }

    public String getNombre() {
        return nombre;
    }

    public float getSueldo() {
        return sueldo;
    }

    public Date getF_nac() {
        return f_nac;
    }

    



}
