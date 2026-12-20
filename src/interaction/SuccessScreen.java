/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interaction;

import control.OperationContext;
import control.SelfOrderKioskProxy;

/**
 *
 * @author 2005m
 */
public class SuccessScreen extends Screen {

    public SuccessScreen(OperationContext operationContext) {
        super(operationContext);
    }

    public Screen show() {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        kiosk.clearScreen();
        kiosk.setMode(1);
        kiosk.setDescription(TextConstants.textSuccessReservation);
        
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        SportSelectionScreen nextScreen = new SportSelectionScreen(operationContext);
        return nextScreen;
    }

    public void configureButtons() {

    }

}
