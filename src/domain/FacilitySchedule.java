/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author 2005m
 */
public class FacilitySchedule implements Serializable {

    private Map<SportFacility, Map<LocalDateTime, Integer>> reservations;

    public FacilitySchedule() {
        deserialize();
        deleteOldReservations();
        reservations.forEach((sportFacility, dates) -> {
    dates.forEach((dateTime, quantity) -> {
        System.out.println("Instalación: " + sportFacility);
        System.out.println("Fecha: " + dateTime);
        System.out.println("Cantidad: " + quantity);
    });
});
    }

    public boolean reservate(LocalDateTime date, SportFacility facility) {
        if (!reservations.containsKey(facility)) {
            reservations.put(facility, new HashMap<LocalDateTime, Integer>());
        }
        Map<LocalDateTime, Integer> facilityReservations = reservations.get(facility);
        if (facilityReservations.containsKey(date)) {
            facilityReservations.put(date, facilityReservations.get(date) + 1);
        } else {
            facilityReservations.put(date, 1);
        }
        serialize();
        return true;
    }

    public int bookingCountAt(LocalDateTime date, SportFacility facility) {
        Map<LocalDateTime, Integer> sportReservations = reservations.get(facility);
        int numReservations = 0;
        if (sportReservations != null) {
            numReservations = sportReservations.getOrDefault(date, 0);
        }
        return numReservations;
    }

    private void serialize() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("./config/reservations.dat"))) {
            out.writeObject(reservations);
        } catch (IOException e) {
            System.err.println("Error al abrir el fichero: " + e.getMessage());
        }
    }

    private void deserialize() {
        reservations = new HashMap<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("./config/reservations.dat"))) {
            reservations = (Map<SportFacility, Map<LocalDateTime, Integer>>) in.readObject();
        } catch (EOFException e) {
        } catch (IOException e) {
            System.err.println("Error al abrir el fichero: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontro la clase: " + e.getMessage());
        }
    }

    public void deleteOldReservations() {
        if (!reservations.isEmpty()) {
            LocalDateTime limit = LocalDateTime.now().minusDays(10);

            for (Map<LocalDateTime, Integer> facilityReservations : reservations.values()) {
                facilityReservations.keySet().removeIf(date -> date.isBefore(limit));
            }
            serialize();
        }
    }
}
