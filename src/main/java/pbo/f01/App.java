package pbo.f01;

import jakarta.persistence.*;
import pbo.f01.model.ParkingArea;
import pbo.f01.model.Vehicle;

import java.util.List;
import java.util.Scanner;

/**
 * Driver class utama
 * Nama: Rimanda Santa Risa Panjaitan
 * Nim: 12S24049
 */

public class App {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("parkit-pu");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EntityManager em = emf.createEntityManager();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty() || line.equals("---")) {
                break;
            }

            String[] tokens = line.split("#");
            String command = tokens[0];

            switch (command) {
                case "area-add":
                    if (tokens.length == 4) {
                        String areaName = tokens[1];
                        int capacity = Integer.parseInt(tokens[2]);
                        String allowedType = tokens[3];

                        em.getTransaction().begin();
                        ParkingArea area = new ParkingArea(areaName, capacity, allowedType);
                        em.persist(area);
                        em.getTransaction().commit();
                    }
                    break;

                case "vehicle-add":
                    if (tokens.length == 4) {
                        String plateNumber = tokens[1];
                        String owner = tokens[2];
                        String type = tokens[3];

                        em.getTransaction().begin();
                        Vehicle vehicle = new Vehicle(plateNumber, owner, type);
                        em.persist(vehicle);
                        em.getTransaction().commit();
                    }
                    break;

                case "park":
                    if (tokens.length == 3) {
                        String plateNumber = tokens[1];
                        String areaName = tokens[2];

                        em.getTransaction().begin();
                        Vehicle vehicle = em.find(Vehicle.class, plateNumber);
                        ParkingArea area = em.find(ParkingArea.class, areaName);

                        // Jalankan seluruh rangkaian validasi dari soal
                        if (vehicle != null && area != null) {
                            boolean typeMatch = vehicle.getType().equals(area.getAllowedType());
                            boolean spaceAvailable = area.getVehicles().size() < area.getCapacity();

                            if (typeMatch && spaceAvailable) {
                                vehicle.setParkingArea(area);
                                area.getVehicles().add(vehicle);
                                em.merge(vehicle);
                            }
                        }
                        em.getTransaction().commit();
                    }
                    break;

                case "display-all":
                    // Mengambil area diurutkan berdasarkan nama secara Ascending
                    List<ParkingArea> areas = em.createQuery(
                            "SELECT a FROM ParkingArea a ORDER BY a.name ASC", ParkingArea.class)
                            .getResultList();

                    for (ParkingArea a : areas) {
                        // Format cetak: <name> <allowed_type> <capacity>|<current_vehicles_count>
                        System.out.println(a.getName() + " " + a.getAllowedType() + " " + a.getCapacity() + "|" + a.getVehicles().size());
                        
                        // Kendaraan di dalamnya otomatis terurut secara ASC berkat anotasi @OrderBy di model
                        for (Vehicle v : a.getVehicles()) {
                            // Format cetak: <plate_number> <owner> <type>
                            System.out.println(v.getPlateNumber() + " " + v.getOwner() + " " + v.getType());
                        }
                    }
                    break;
            }
        }

        em.close();
        emf.close();
        scanner.close();
    }
}