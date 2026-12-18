/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lhm.bridge;

public class StandardCareCharge extends CarePlanCharge {
    public StandardCareCharge(SettlementImplementor settlement, double baseAmount, String description) {
        super(settlement, baseAmount, description);
    }

    @Override
    public double calculateTotal() {
        return baseAmount;
    }
}
