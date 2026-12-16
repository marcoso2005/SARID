/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import domain.Sport;

/**
 *
 * @author 2005m
 */
public class OperationContext {
    private SportsCenter sportCenter;
    private ShoppingCart shoppingCart;
    private SelfOrderKioskProxy kiosk;

    public OperationContext(SportsCenter sportCenter,SelfOrderKioskProxy kiosk) {
        this.sportCenter = sportCenter;
        this.kiosk = kiosk;
        shoppingCart = new ShoppingCart();
        kiosk.setMode(0);
    }

    public SportsCenter getSportCenter() {
        return sportCenter;
    }

    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }
    
    public Sport getSelectedSport(){
        return shoppingCart.getSport();
    }
    
    public SelfOrderKioskProxy getKiosk(){
        return kiosk;
    }
}
