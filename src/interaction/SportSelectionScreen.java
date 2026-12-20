/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interaction;

import control.OperationContext;
import control.SelfOrderKioskProxy;
import domain.Sport;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 2005m
 */
public class SportSelectionScreen extends Screen {

    public SportSelectionScreen(OperationContext operationContext) {
        super(operationContext);
        operationContext.getKiosk().setMode(0);
    }

    public Screen show() {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        kiosk.clearScreen();
        kiosk.setTitle(TextConstants.titleSelectFacility);
        List<Sport> sports = new ArrayList<>(operationContext.getSportCenter().getSports());
        
        this.configureButtons(sports);
        
        char selectedChar = kiosk.waitEvent(30);
        
        Screen nextScreen = this;
        if(selectedChar == 'T'){
            nextScreen = new LenguageSelectionScreen(operationContext);
        }else if (selectedChar >= 'A' && selectedChar <= 'O'){
            int selectedOption = selectedChar - 'A';
            operationContext.getShoppingCart().setSport(sports.get(selectedOption));
            nextScreen = new SportFacilitySelectionScreen(operationContext);
        }
        
        return nextScreen;
    }

    public void configureButtons(List<Sport> sports) {
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        super.configureButtons();
        
        char optionNumber = 'A';
        for (Sport s : sports) {
            kiosk.setOperation(optionNumber, s.getName());
            optionNumber++;
        }
        
        kiosk.setOperation('T', TextConstants.changeIdiom);
    }

}
