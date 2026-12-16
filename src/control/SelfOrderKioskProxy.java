/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.util.List;
import sienens.SelfOrderKiosk;

/**
 *
 * @author 2005m
 */
public class SelfOrderKioskProxy {

    private SelfOrderKiosk kiosk;
    private TranslatorManager translator;

    public SelfOrderKioskProxy(TranslatorManager translator) {
        kiosk = new SelfOrderKiosk();
        this.translator = translator;
    }
    
    public void setoperation(char optionNumber, String text) {
        
    }
    
    public void setTitle(String title){
        
    }
    
    public void setDescription(String description){
        
    }
    
    public char waitEvent(int time){
        return '0';
    }
    
    public long getCardNumber(){
        return 0;
    }
    
    public void print(List<String> ticket){
        
    }
    
    public void setMode(int mode){
        
    }
    
    public void clearScreen(){
        
    }
}
