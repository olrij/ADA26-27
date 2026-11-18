package com.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name = "DNI")
public class DNI {

    @Id 
    @Column(length = 9)
    String num;

    @Column(length = 9,nullable = false)
    String equipo_exp;

    @Column(length = 80,nullable = false)

    String nombre_padre;

    @Column(length = 80,nullable = false)
    String nombre_madre;

    @OneToOne(mappedBy = "dni")
    Persona persona;

    public DNI(){

    }

    public DNI(String num, String equipo_exp, String nombre_padre, String nombre_madre) {
        this.num = num;
        this.equipo_exp = equipo_exp;
        this.nombre_padre = nombre_padre;
        this.nombre_madre = nombre_madre;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public void setEquipo_exp(String equipo_exp) {
        this.equipo_exp = equipo_exp;
    }

    public void setNombre_padre(String nombre_padre) {
        this.nombre_padre = nombre_padre;
    }

    public void setNombre_madre(String nombre_madre) {
        this.nombre_madre = nombre_madre;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public String getNum() {
        return num;
    }

    public String getEquipo_exp() {
        return equipo_exp;
    }

    public String getNombre_padre() {
        return nombre_padre;
    }

    public String getNombre_madre() {
        return nombre_madre;
    }

    public Persona getPersona() {
        return persona;
    }

    @Override
    public String toString() {
        return "DNI [num=" + num + ", equipo_exp=" + equipo_exp + ", nombre_padre=" + nombre_padre + ", nombre_madre="
                + nombre_madre + ", persona=" + persona + "]";
    }

    
    

    

    





}
