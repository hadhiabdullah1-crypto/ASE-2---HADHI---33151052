/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

public class PrescribedMedication extends CareItem {
    private final String dosageGuide;
    private final boolean refillEligible;

    public PrescribedMedication(String itemId, String title, double standardFee,
                                String dosageGuide, boolean refillEligible) {
        super(itemId, title, standardFee);
        this.dosageGuide = dosageGuide;
        this.refillEligible = refillEligible;
    }

    public String getDosageGuide() {
        return dosageGuide;
    }

    public boolean isRefillEligible() {
        return refillEligible;
    }

    @Override
    public double calculateFee() {
        return refillEligible ? getStandardFee() * 0.95 : getStandardFee();
    }
}