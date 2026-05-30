package pbo.f01;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import pbo.f01.model.ParkingArea;
import pbo.f01.model.Vehicle;

/**
 * Driver class utama
 * Nama: Rimanda Santa Risa Panjaitan
 * Nim: 12S24049
 */

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("parkit-pu");

        EntityManager em = emf.createEntityManager();

        ParkingArea carArea =
                new ParkingArea("Area Mobil A", 10, "car");

        Vehicle vehicle1 =
                new Vehicle("BK1234AA", "Rimanda", "car");

        vehicle1.setParkingArea(carArea);

        em.getTransaction().begin();

        em.persist(carArea);
        em.persist(vehicle1);

        em.getTransaction().commit();

        System.out.println("Data berhasil disimpan!");

        em.close();
        emf.close();
    }
}