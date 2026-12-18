/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lhm.bridge;

public class InsuranceSettlement implements SettlementImplementor {
    private final String policyNumber;
    private final String insurerName;
    private final double coveragePercent;
    private final double deductibleAmount;
    private final boolean policyActive;

    public InsuranceSettlement(String policyNumber, String insurerName,
                             double coveragePercent, double deductibleAmount,
                             boolean policyActive) {
        this.policyNumber = policyNumber;
        this.insurerName = insurerName;
        this.coveragePercent = coveragePercent;
        this.deductibleAmount = deductibleAmount;
        this.policyActive = policyActive;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public double getCoveragePercent() {
        return coveragePercent;
    }

    public double getDeductibleAmount() {
        return deductibleAmount;
    }

    @Override
    public boolean verifyEligibility(String planId, String policyId) {
        return policyActive && policyNumber.equals(policyId);
    }

    @Override
    public void settleAmount(String planId, double amount) {
        double covered = Math.max(0.0, (amount - deductibleAmount) * (coveragePercent / 100.0));
        System.out.printf("[InsuranceSettlement:%s] Plan %s settled %.2f via %s%n",
                policyNumber, planId, covered, insurerName);
    }
}
