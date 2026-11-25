package com.ada;

import java.util.List;

import com.entities.Persona;
import com.entities.Titulo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        
        GestorDB g=new GestorDB();

        g.introducirDatosPrueba();

        /* 
        List<Titulo> titulosP1 = g.buscarTitulosPersona(1);

        System.out.println(titulosP1);
        */

        //g.borrarPersona(2);

        //g.borrarFactura(5);

        //g.borrarTitulo("DAM", 2026);

        //g.consultarFacturas();

        //g.consultarPersonaMayorSueldo();
        
        //g.consultarPersonaYDNI();

        //g.consultarFacturasPersona(2);


        
    }
}