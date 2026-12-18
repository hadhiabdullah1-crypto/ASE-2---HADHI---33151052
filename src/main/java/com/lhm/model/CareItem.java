/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

public abstract class CareItem {
    private final String itemId;
    private final String title;
    private final double standardFee;

    protected CareItem(String itemId, String title, double standardFee) {
        if (standardFee < 0) {
            throw new IllegalArgumentException("Standard fee cannot be negative.");
        }
        this.itemId = itemId;
        this.title = title;
        this.standardFee = standardFee;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public double getStandardFee() {
        return standardFee;
    }

    public abstract double calculateFee();
}