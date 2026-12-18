/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

public class ClinicalConsultation extends CareItem {
    private final String roomNumber;
    private final int durationMins;

    public ClinicalConsultation(String itemId, String title, double standardFee,
                                String roomNumber, int durationMins) {
        super(itemId, title, standardFee);
        this.roomNumber = roomNumber;
        this.durationMins = durationMins;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getDurationMins() {
        return durationMins;
    }

    @Override
    public double calculateFee() {
        double extraBlocks = Math.max(0, (durationMins - 15) / 15.0);
        return getStandardFee() + (Math.ceil(extraBlocks) * 20.0);
    }
}