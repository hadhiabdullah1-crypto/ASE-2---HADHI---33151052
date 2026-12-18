/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

public class ExternalLabReferral {
    private final String referralId;
    private final String labPartnerCode;
    private final String testName;
    private final double referralSurcharge;

    public ExternalLabReferral(String referralId, String labPartnerCode,
                               String testName, double referralSurcharge) {
        this.referralId = referralId;
        this.labPartnerCode = labPartnerCode;
        this.testName = testName;
        this.referralSurcharge = referralSurcharge;
    }

    public String getReferralId() {
        return referralId;
    }

    public String getLabPartnerCode() {
        return labPartnerCode;
    }

    public String getTestName() {
        return testName;
    }

    public double getReferralSurcharge() {
        return referralSurcharge;
    }

    public double getReferralFee() {
        return referralSurcharge;
    }
}