/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interaction;

import control.OperationContext;
import sienens.SelfOrderKiosk;

/**
 *
 * @author 2005m
 */
public class Screen {
    protected OperationContext operationContext;
    
    Screen(OperationContext operationContext){
        this.operationContext = operationContext;
    }
    
    protected void configureButtons(){
        operationContext.getKiosk().setOperation('U', TextConstants.cancel);
    }
    
    public Screen show(){
        return null;
    }
    
    public SelfOrderKiosk getSelfOrderKiosk(){
        return null;
    }
}
