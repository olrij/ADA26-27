package com.ada;

import com.entities.Persona;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf =Persistence.createEntityManagerFactory("miBD");

        EntityManager em = emf.createEntityManager();

        Persona p=new Persona("30000432A","Pepito Péerez",2000,null);


        em.getTransaction().begin();

        em.persist(p);

        em.getTransaction().commit();

        em.close();



        
    }
}