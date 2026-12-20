/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interaction;

import control.OperationContext;
import control.SelfOrderKioskProxy;
import control.ShoppingCart;
import domain.FacilitySchedule;
import domain.SportFacility;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.CommunicationException;
import urjc.UrjcBankServer;

/**
 *
 * @author 2005m
 */
public class PaymentScreen extends Screen {

    public PaymentScreen(OperationContext operationContext) {
        super(operationContext);
    }

    public Screen show() {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        kiosk.clearScreen();
        
        this.configureButtons();

        ShoppingCart shoppingCart = operationContext.getShoppingCart();
        SportFacility sportFacility = shoppingCart.getSportFacility();
        BigDecimal price = sportFacility.getPrice();

        kiosk.setMode(1);
        kiosk.setTitle(TextConstants.titlePayment);

        StringBuilder description = new StringBuilder();
        description.append(sportFacility.getName()).append("\n")
                .append(kiosk.formatDate(shoppingCart.getReservation())).append("\n")
                .append(kiosk.formatTime(shoppingCart.getReservation())).append("\n")
                .append(TextConstants.textPrice).append(price).append(" €").append("\n");

        description.append("\n").append(TextConstants.textDescription).append("\n")
                .append(sportFacility.getDescription());
        kiosk.setDescription(description.toString());

        char selectedChar = kiosk.waitEvent(30);
        Screen nextScreen = this;
        if(selectedChar == '1'){
            Long cardNumber = kiosk.getCardNumber();
            UrjcBankServer bank = new UrjcBankServer();
            try {
                bank.doOperation(cardNumber, price.intValue());
                FacilitySchedule facilitySchedule = operationContext.getSportCenter().getFacilitySchedule();
                facilitySchedule.reservate(shoppingCart.getReservation(), sportFacility);
                List tiket = new ArrayList<String>();
                tiket.add(description.toString());
                kiosk.print(tiket);
                nextScreen = new SuccessScreen(operationContext);
            } catch (CommunicationException ex) {
                Logger.getLogger(PaymentScreen.class.getName()).log(Level.SEVERE, null, ex);
            }
        }else if(selectedChar == 'A'){
            nextScreen = new SportFacilitySelectionScreen(operationContext);
        }else if (selectedChar == 'B'){
            nextScreen = new SportSelectionScreen(operationContext);
        }
        
        return nextScreen;
    }

    @Override
    public void configureButtons() {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        kiosk.setOperation('A', TextConstants.previousPage);
        kiosk.setOperation('B', TextConstants.cancel);
    }

    private void writePatmentToLog() {

    }

}
