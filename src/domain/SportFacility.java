/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.Objects;

/**
 *
 * @author 2005m
 */
public class SportFacility implements Comparable<SportFacility>, Serializable {

    private String name;
    private String description;
    private int reservationLimit;
    private BigDecimal price;
    private LocalTime opening;
    private LocalTime closing;

    public SportFacility(String name) {
        this.name = name;
    }

    public SportFacility(String name, String description, int reservationLimit, BigDecimal price, LocalTime opening, LocalTime closing) {
        this.name = name;
        this.description = description;
        this.reservationLimit = reservationLimit;
        this.price = price;
        this.opening = opening;
        this.closing = closing;
    }

    public int getReservationLimit() {
        return reservationLimit;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalTime getOpening() {
        return opening;
    }

    public LocalTime getClosing() {
        return closing;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 19 * hash + Objects.hashCode(this.name);
        hash = 19 * hash + Objects.hashCode(this.description);
        hash = 19 * hash + this.reservationLimit;
        hash = 19 * hash + Objects.hashCode(this.price);
        hash = 19 * hash + Objects.hashCode(this.opening);
        hash = 19 * hash + Objects.hashCode(this.closing);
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
        final SportFacility other = (SportFacility) obj;
        if (this.reservationLimit != other.reservationLimit) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (!Objects.equals(this.description, other.description)) {
            return false;
        }
        if (!Objects.equals(this.price, other.price)) {
            return false;
        }
        if (!Objects.equals(this.opening, other.opening)) {
            return false;
        }
        return Objects.equals(this.closing, other.closing);
    }

    @Override
    public int compareTo(SportFacility o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return "SportFacility{" + "name=" + name + ", description=" + description + ", reservationLimit=" + reservationLimit + ", price=" + price + ", opening=" + opening + ", closing=" + closing + '}';
    }

}
