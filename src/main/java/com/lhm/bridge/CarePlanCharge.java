/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lhm.bridge;

public abstract class CarePlanCharge {
    protected final SettlementImplementor settlement;
    protected final double baseAmount;
    protected final String description;

    protected CarePlanCharge(SettlementImplementor settlement, double baseAmount, String description) {
        this.settlement = settlement;
        this.baseAmount = baseAmount;
        this.description = description;
    }

    public abstract double calculateTotal();

    public boolean processSettlement(String planId, String policyId) {
        double total = calculateTotal();
        if (settlement.verifyEligibility(planId, policyId)) {
            settlement.settleAmount(planId, total);
            return true;
        }
        return false;
    }
}
