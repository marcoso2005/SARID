/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interaction;

import control.OperationContext;
import control.SelfOrderKioskProxy;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 2005m
 */
public class LenguageSelectionScreen extends Screen{
    
    public LenguageSelectionScreen(OperationContext operationContext) {
        super(operationContext);
        operationContext.getKiosk().setMode(0);
    }
    
    public Screen show(){
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        kiosk.clearScreen();
        kiosk.setTitle(TextConstants.titleSelectidiom);
        String [] lenguajes = kiosk.getTranslatorName();
        
        this.configureButtons(lenguajes);
        
        char selectedChar = kiosk.waitEvent(30);
        
        Screen nextScreen = new SportSelectionScreen(operationContext);
        if (selectedChar >= 'A' && selectedChar <= 'O'){
            int selectedOption = selectedChar - 'A';
            kiosk.setCurrentTranslator(lenguajes[selectedOption]);
        }
        
        return nextScreen;
    }
    
    public void configureButtons(String [] lenguajes){
        SelfOrderKioskProxy kiosk = operationContext.getKiosk();
        
        char optionNumber = 'A';
        for (String n : lenguajes) {
            kiosk.setOperation(optionNumber, n);
            optionNumber++;
        }
        
        kiosk.setOperation('U', TextConstants.cancel);
    }
    
}
