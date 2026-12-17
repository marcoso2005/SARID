/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import interaction.Screen;
import interaction.SportSelectionScreen;

/**
 *
 * @author 2005m
 */
public class TicketDispenserManager {
    public void start(){
        SportsCenter sportCenter = new SportsCenter();
        TranslatorManager translatorManager = new TranslatorManager();
        SelfOrderKioskProxy kiosk = new SelfOrderKioskProxy(translatorManager);
        OperationContext operationContext = new OperationContext(sportCenter,kiosk);
        Screen nextScreen = new SportSelectionScreen(operationContext);
        while(true){
            nextScreen = nextScreen.show();
        }
    }
}
