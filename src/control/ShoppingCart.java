/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import domain.Sport;
import domain.SportFacility;
import java.time.LocalDateTime;

/**
 *
 * @author 2005m
 */
public class ShoppingCart {
    private LocalDateTime reservation;
    private Sport selectedSport;
    private SportFacility selectedSportFacility;
    
    public void clear(){
        
    }

    public LocalDateTime getReservation() {
        return reservation;
    }

    public Sport getSport() {
        return selectedSport;
    }

    public SportFacility getSportFacility() {
        return selectedSportFacility;
    }

    public void setReservation(LocalDateTime reservation) {
        this.reservation = reservation;
    }

    public void setSport(Sport sport) {
        this.selectedSport = sport;
    }

    public void setSportFacility(SportFacility sportFacility) {
        this.selectedSportFacility = sportFacility;
    }
    
    
    
    
    
    
}
