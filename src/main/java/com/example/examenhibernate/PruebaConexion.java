package com.example.examenhibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PruebaConexion {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("default");

        EntityManager em = emf.createEntityManager();

        System.out.println("Conexión con Hibernate correcta");

        em.close();
        emf.close();
    }
}
