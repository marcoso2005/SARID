/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import domain.FacilitySchedule;
import domain.Sport;
import domain.SportFacility;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Set;
import java.util.TreeSet;
import java.math.BigDecimal;
import java.time.LocalTime;

/**
 *
 * @author 2005m
 */
public class SportsCenter {

    private String name;
    private TreeSet<Sport> sportSet;
    private FacilitySchedule facilitySchedule;

    public SportsCenter() {
        this.sportSet = new TreeSet<>();
        loadData();
    }

    public Set<Sport> getSports() {
        return sportSet;
    }

    public FacilitySchedule getFacilitySchedule() {
        return facilitySchedule;
    }

    public String getName() {
        return name;
    }

    private void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader("./config/config.txt"))) {
            String line = br.readLine();
            this.name = line;
            String[] splitedData;
            Sport sport;
            while ((line = br.readLine()) != null) {
                line = line.replaceAll("\\s*,\\s*", ",");
                splitedData = line.split(",");
                sport = new Sport(splitedData[0]);
                if (!sportSet.contains(sport)) {
                    sportSet.add(sport);
                } else {
                    sport = sportSet.floor(sport);
                }

                sport.addSportFacility(new SportFacility(
                        splitedData[2],
                        splitedData[5],
                        Integer.parseInt(splitedData[3]),
                        new BigDecimal(splitedData[4].trim().replace("€", "")),
                        LocalTime.of(Integer.parseInt(splitedData[1].split("-")[0].trim()), 0),
                        LocalTime.of(Integer.parseInt(splitedData[1].split("-")[1].trim()), 0)
                ));
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error al abrir el fichero: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error al leer el fichero: " + e.getMessage());
        }
        
        facilitySchedule = new FacilitySchedule();
    }

}
