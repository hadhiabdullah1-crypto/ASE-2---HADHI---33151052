/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lhm.bridge;

public class SelfPaySettlement implements SettlementImplementor {
    private final String payerName;
    private final double discountRate;

    public SelfPaySettlement(String payerName, double discountRate) {
        this.payerName = payerName;
        this.discountRate = discountRate;
    }

    @Override
    public boolean verifyEligibility(String planId, String policyId) {
        return true;
    }

    @Override
    public void settleAmount(String planId, double amount) {
        double discounted = amount * (1.0 - discountRate);
        System.out.printf("[SelfPaySettlement:%s] Plan %s settled %.2f (discount %.0f%%)%n",
                payerName, planId, discounted, discountRate * 100);
    }
}