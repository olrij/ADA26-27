package com.ada;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.entities.DNI;
import com.entities.Factura;
import com.entities.Persona;
import com.entities.PkTitulo;
import com.entities.Titulo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class GestorDB {

    EntityManagerFactory emf =Persistence.createEntityManagerFactory("miBD");

    EntityManager em;

    public GestorDB(){

        em=emf.createEntityManager();

    }

    public void introducirDatosPrueba(){

        Persona p1=new Persona(1,"Nombre 1",2000,null,null,null,null);
        Persona p2=new Persona(2,"Nombre 2",1800,null,null,null,null);

        DNI dni1=new DNI("20111234A","ASD123456","Pasre","Masre");
        DNI dni2=new DNI("30111234A","QWS123456","Pasre1","Masre");

        p1.setDni(dni1);
        p2.setDni(dni2);


        Factura f1=new Factura(1,2000);
        Factura f2=new Factura(2,1000);
        Factura f3=new Factura(3,2000);
        Factura f4=new Factura(4,5000);
        Factura f5=new Factura(5,12000);


        f1.setPersona(p1);
        f2.setPersona(p1);
        f3.setPersona(p1);

        f4.setPersona(p2);
        f5.setPersona(p2);




        Titulo t1=new Titulo(new PkTitulo("DAM",2026),null);
        Titulo t2=new Titulo(new PkTitulo("SMR",2024),null);


        Titulo t3=new Titulo(new PkTitulo("DAM",2027),null);

        ArrayList<Titulo> titulosP1=new ArrayList<>();
        titulosP1.add(t1);
        titulosP1.add(t2);

        ArrayList<Titulo> titulosP2=new ArrayList<>();
        titulosP2.add(t3);


        p1.setTitulos(titulosP1);
        p2.setTitulos(titulosP2);


         em.getTransaction().begin();
         
         em.persist(f1);
         em.persist(f2);
         em.persist(f3);
         em.persist(f4);
         em.persist(f5);

        em.getTransaction().commit();
    }

    public List<Titulo> buscarTitulosPersona(int codPersona){

        Persona p = em.find(Persona.class,codPersona);

        return p.getTitulos();

    }

    public void borrarPersona(int codPersona){

        em.getTransaction().begin();
         
        Persona p = em.find(Persona.class,codPersona);


        // Para evitar problemas desvinculo persona de sus titulos y facturas
        // La desvinculación de Facturas se debe hacer desde ese lado 
        // porque es el lado propietario de la relación
        p.setTitulos(null);

        List<Factura> facturas = p.getFacturas();

        for(Factura f:facturas){
            f.setPersona(null);
        }


        // Realizo el borrado
        em.remove(p);

        em.getTransaction().commit();


    }

    public void borrarFactura(int idFactura){

        em.getTransaction().begin();
         
        Factura f = em.find(Factura.class,idFactura);


        // Realizo el borrado
        em.remove(f);

        em.getTransaction().commit();
    }

    public void borrarTitulo(String nomT,int annioT){

        em.getTransaction().begin();
         
        Titulo t = em.find(Titulo.class,new PkTitulo(nomT,annioT));


        // Para evitar problemas desvinculo persona de sus titulos. 
        // Hay que hacerlo desde el lado propietario de la relación
        

        // Realizo el borrado

        List<Persona> personas = t.getPersonas();

        for(Persona p:personas){
            p.setTitulos(null);
        }

        em.remove(t);

        em.getTransaction().commit();
    }

    public void consultarFacturas(){

        String sql="SELECT f FROM Factura f"; 
        List<Factura> facturas = em.createQuery(sql).getResultList();

        for(Factura f:facturas){
            System.out.println(f);
        }
    }

    public void consultarFacturasSuperioresAX(float limite){

        String sql="SELECT p,f FROM Factura f,Persona p WHERE f.persona=p AND f.cantidad>:lim"; 
        List result = em.createQuery(sql).setParameter("lim", limite).getResultList();

        
        Iterator resultIT = result.iterator();

        while(resultIT.hasNext()){
            Object[] registro = (Object[])resultIT.next();
            Factura factura = (Factura) registro[1];       
            Persona persona = (Persona) registro[0];
            System.out.println(persona);
            System.out.println(factura);

        }

    }

    public void consultarMayorSueldo(){

        float sueldoMasALto= (float) em.createNamedQuery("mayorSueldo").getSingleResult();

        System.out.println(sueldoMasALto);
    }

    public void consultarPersonaMayorSueldo(){

        List<Persona> personas= (List<Persona>) em.createNamedQuery("personaMayorSueldo").getResultList();

        for(Persona p:personas){
            System.out.println(p);
        }

    }

    public void consultarPersonaMasTitulos(){

        List personasNum= em.createNamedQuery("personaConMasTitulos").getResultList();

        Iterator pIt = personasNum.iterator();

        while(pIt.hasNext()){
            Object[] registro=(Object[]) pIt.next();
            Persona p=(Persona) registro[0];
            int num=(int) registro[1];
            System.out.println(p);
            System.out.println(num);


        }

    }

    public void consultarPersonaYDNI(){

        List personasNum= em.createNamedQuery("personasYDNI").getResultList();

        Iterator pIt = personasNum.iterator();

        while(pIt.hasNext()){
            Object[] registro=(Object[]) pIt.next();
            Persona p=(Persona) registro[0];
            DNI dni=(DNI) registro[1];
            System.out.println(""+p+dni);



        }

    }

    public void consultarFacturasPersona(int codPersona){

        String sql="SELECT f FROM Factura f,Persona p WHERE f.persona=p AND p.cod= :codP";

        List<Factura> facturas= (List<Factura>) em.createQuery(sql).setParameter("codP", codPersona).getResultList();

        for(Factura f:facturas){
            System.out.println(f);
        }

    }

    public void consultarFacturasSuperioresAX(int codPersona,int limite){

        String sql="SELECT f FROM Factura f,Persona p WHERE f.persona=p AND p.cod= :codP AND t.cantidad> :limS";

        List<Factura> facturas= (List<Factura>) em.createQuery(sql).setParameter("codP", codPersona).setParameter("limS",limite).getResultList();

        for(Factura f:facturas){
            System.out.println(f);
        }

    }









    public void cerrar(){
        em.close();
    }

}
