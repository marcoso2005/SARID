/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interaction;

import control.OperationContext;
import control.SelfOrderKioskProxy;
import control.ShoppingCart;
import control.SportsCenter;
import domain.FacilitySchedule;
import domain.Sport;
import domain.SportFacility;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 *
 * @author 2005m
 */
public class SportFacilitySelectionScreen extends Screen {

    private LocalDateTime showDate;

    public SportFacilitySelectionScreen(OperationContext operationContext) {
        super(operationContext);
        operationContext.getKiosk().setMode(0);
        showDate = LocalDateTime.now()
                .withMinute(0)
                .withSecond(0)
                .withNano(0);
    }

    public Screen show() {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        kiosk.clearScreen();

        this.configureButtons();

        SportsCenter sportsCenter = this.operationContext.getSportCenter();
        Sport selectedSport = operationContext.getShoppingCart().getSport();
        FacilitySchedule facilitySchedule = sportsCenter.getFacilitySchedule();
        Set<SportFacility> facilitiesSet = selectedSport.getFacilitySet();
        List<SportFacility> facilitiesList = new ArrayList<>();

        kiosk.setTitle(TextConstants.titleSelectFacilityPrefix, showDate);

        char optionNumber = 'A';
        for (SportFacility sf : facilitiesSet) {
            if (facilitySchedule.bookingCountAt(showDate, sf) < sf.getReservationLimit()) {
                if (sf.getOpening().getHour() <= showDate.getHour() && sf.getClosing().getHour() > showDate.getHour()) {
                    kiosk.setOperation(optionNumber, sf.getName() + " - " + sf.getPrice() + "€");
                    facilitiesList.add(sf);
                    optionNumber++;
                }
            }
        }

        char selectedChar = kiosk.waitEvent(30);

        Screen nextScreen = this;
        if (selectedChar == 'U') {
            nextScreen = new SportSelectionScreen(operationContext);
        } else if (selectedChar == 'T') {
            nextScreen = new LenguageSelectionScreen(operationContext);
        } else if (selectedChar == 'P') {
            if (showDate.minusDays(1).getDayOfMonth() < LocalDate.now().getDayOfMonth()) {
                nextScreen = this;
            } else {
                showDate = showDate.minusDays(1);
            }
        } else if (selectedChar == 'Q') {
            showDate = showDate.plusDays(1);
        } else if (selectedChar == 'R') {
            if (showDate.getDayOfMonth() == LocalDate.now().getDayOfMonth() && showDate.minusHours(1).getHour() < LocalTime.now().getHour()) {
                nextScreen = this;
                
            } else {
                showDate = showDate.minusHours(1);
            }
        } else if (selectedChar == 'S') {
            showDate = showDate.plusHours(1);
        } else if (selectedChar >= 'A' && selectedChar <= 'O') {
            int selectedOption = selectedChar - 'A';
            ShoppingCart shoppingCart = operationContext.getShoppingCart();
            shoppingCart.setSportFacility(facilitiesList.get(selectedOption));
            shoppingCart.setReservation(showDate);
            nextScreen = new PaymentScreen(operationContext);
        }
        
        return nextScreen;
    }

    @Override
    public void configureButtons() {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        super.configureButtons();
        kiosk.setOperation('P', TextConstants.previousDay);
        kiosk.setOperation('Q', TextConstants.followingDay);
        kiosk.setOperation('R', TextConstants.previousHour);
        kiosk.setOperation('S', TextConstants.followingHour);
    }
}
