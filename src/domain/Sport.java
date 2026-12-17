/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author 2005m
 */
public class Sport implements Comparable<Sport> {
    private String name;
    private TreeSet<SportFacility> sportsFacilitySet;

    public Sport(String name) {
        sportsFacilitySet = new TreeSet<>();
        this.name = name;
    }
    
    public Set<SportFacility> getFacilitySet() {
        return sportsFacilitySet;
    } 

    public void addSportFacility(SportFacility facility) {
        this.sportsFacilitySet.add(facility);
    }

    public String getName() {
        return name;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + Objects.hashCode(this.name);
        hash = 41 * hash + Objects.hashCode(this.sportsFacilitySet);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Sport other = (Sport) obj;
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        return Objects.equals(this.sportsFacilitySet, other.sportsFacilitySet);
    }
    
    @Override
    public int compareTo(Sport other) {
        return this.name.compareToIgnoreCase(other.name);
    }
    
    @Override
    public String toString() {
        return "Sport{" + "name=" + name + ", sportsFacilitySet=" + sportsFacilitySet + '}';
    }
    
}
