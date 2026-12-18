/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CarePlan {
    private final String planId;
    private final String visitId;
    private final Client client;
    private final LocalDate visitDate;
    private String planStatus;
    private String claimStatus = "PENDING";
    private double totalPayable;
    private double selfPayBalance;

    // Composition (1..*): owned items created/managed within the care plan
    private final List<CareItem> careItems = new ArrayList<>();

    // Aggregation (0..*): external lab referrals associated with the plan
    private final List<ExternalLabReferral> labReferrals = new ArrayList<>();

    public CarePlan(String planId, String visitId, Client client, LocalDate visitDate) {
        this.planId = planId;
        this.visitId = visitId;
        this.client = client;
        this.visitDate = visitDate;
        this.planStatus = "DRAFT";
    }

    public String getPlanId() {
        return planId;
    }

    public String getVisitId() {
        return visitId;
    }

    public Client getClient() {
        return client;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public String getPlanStatus() {
        return planStatus;
    }

    public void setPlanStatus(String planStatus) {
        this.planStatus = planStatus;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }

    public double getTotalPayable() {
        return totalPayable;
    }

    public void setTotalPayable(double totalPayable) {
        this.totalPayable = totalPayable;
    }

    public double getSelfPayBalance() {
        return selfPayBalance;
    }

    public void setSelfPayBalance(double selfPayBalance) {
        this.selfPayBalance = selfPayBalance;
    }

    public void addCareItem(CareItem item) {
        if (item == null) {
            throw new IllegalArgumentException("CareItem cannot be null.");
        }
        careItems.add(item);
        planStatus = "ACTIVE";
    }

    public List<CareItem> getCareItems() {
        return Collections.unmodifiableList(careItems);
    }

    public void addLabReferral(ExternalLabReferral referral) {
        if (referral != null) {
            labReferrals.add(referral);
        }
    }

    public List<ExternalLabReferral> getLabReferrals() {
        return Collections.unmodifiableList(labReferrals);
    }

    public double computeItemsSubtotal() {
        double subtotal = 0.0;
        for (CareItem item : careItems) {
            subtotal += item.calculateFee();
        }
        return subtotal;
    }
}