package com.entities;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="persona")
@NamedQuery(name="mayorSueldo",query = "SELECT MAX(p.sueldo)  FROM Persona p")
@NamedQuery(name="personaMayorSueldo",query = "SELECT p FROM Persona p WHERE p.sueldo = (SELECT MAX(p.sueldo) FROM Persona p)")
@NamedQuery(name="personaConMasTItulos",     query = "SELECT p, COUNT(t) FROM Persona p JOIN p.titulos t " +
            "GROUP BY p " +
            "HAVING COUNT(t) >= ALL (" +
            "   SELECT COUNT(t2) FROM Persona p2 JOIN p2.titulos t2 GROUP BY p2" +
            ")"
) 
@NamedQuery(name="personasYDNI",query="SELECT p,d FROM Persona p,DNI d WHERE p.dni=d")
public class Persona {

    @Id 
    @Column(length = 9)
    int cod;
    @Column
    String nombre;
    @Column
    float sueldo;
    @Column
    Date f_nac;

    @OneToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL) 
    @JoinColumn(name = "dni",referencedColumnName = "num")
    DNI dni;

    @OneToMany(mappedBy = "persona")
    List<Factura> facturas=new ArrayList<>();


    @ManyToMany(fetch = FetchType.LAZY,cascade = CascadeType.PERSIST)
    List<Titulo> titulos=new ArrayList<>();


    public Persona(){

    }


    public Persona(int cod, String nombre, float sueldo, Date f_nac, DNI dni, ArrayList<Factura> facturas,
            ArrayList<Titulo> titulos) {
        this.cod = cod;
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.f_nac = f_nac;
        this.dni = dni;
        this.facturas = facturas;
        this.titulos = titulos;
    }


    public int getCod() {
        return cod;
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


    public DNI getDni() {
        return dni;
    }


    public List<Factura> getFacturas() {
        return facturas;
    }


    public List<Titulo> getTitulos() {
        return titulos;
    }


    public void setCod(int cod) {
        this.cod = cod;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public void setSueldo(float sueldo) {
        this.sueldo = sueldo;
    }


    public void setF_nac(Date f_nac) {
        this.f_nac = f_nac;
    }


    public void setDni(DNI dni) {
        this.dni = dni;
    }


    public void setFacturas(List<Factura> facturas) {
        this.facturas = facturas;
    }


    public void setTitulos(List<Titulo> titulos) {
        this.titulos = titulos;
    }


    @Override
    public String toString() {
        return "Persona [cod=" + cod + ", nombre=" + nombre + ", sueldo=" + sueldo + ", f_nac=" + f_nac + "]";
    }

    

    



}
