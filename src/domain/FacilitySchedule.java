/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 *
 * @author 2005m
 */
public class FacilitySchedule implements Serializable {
    private Map<SportFacility, Map<LocalDateTime, Integer>> reservations;
}
