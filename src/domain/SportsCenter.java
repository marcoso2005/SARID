/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author 2005m
 */
public class SportsCenter {
    private TreeSet<Sport> sportSet;
    private FacilitySchedule facilitySchedule;

    public SportsCenter() {
    }
    
    private void loadData(){
        
    }

    public Set<Sport> getSportSet() {
        return sportSet;
    }

    public FacilitySchedule getFacilitySchedule() {
        return facilitySchedule;
    }
    
    
}
