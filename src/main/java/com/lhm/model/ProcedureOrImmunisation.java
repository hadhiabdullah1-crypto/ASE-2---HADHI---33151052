/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

public class ProcedureOrImmunisation extends CareItem {
    private final int complexityTier;
    private final double specialistFee;

    public ProcedureOrImmunisation(String itemId, String title, double standardFee,
                                   int complexityTier, double specialistFee) {
        super(itemId, title, standardFee);
        this.complexityTier = complexityTier;
        this.specialistFee = specialistFee;
    }

    public int getComplexityTier() {
        return complexityTier;
    }

    public double getSpecialistFee() {
        return specialistFee;
    }

    @Override
    public double calculateFee() {
        return getStandardFee() + specialistFee + (complexityTier * 15.0);
    }
}