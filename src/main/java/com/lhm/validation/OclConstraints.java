/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.validation;

import com.lhm.model.CareItem;
import com.lhm.model.CarePlan;
import java.util.List;

public final class OclConstraints {
    private OclConstraints() {
    }

    public static void checkUpdateCarePlanPre(String visitId, List<CareItem> items) {
        if (visitId == null || visitId.isBlank()) {
            throw new IllegalArgumentException("OCL Pre-condition failed: visitId must not be blank.");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("OCL Pre-condition failed: careItems must not be empty (1..*).");
        }
    }

    public static void checkUpdateCarePlanPost(CarePlan plan, List<CareItem> addedItems, int previousSize) {
        if (plan.getCareItems().size() != previousSize + addedItems.size()) {
            throw new IllegalStateException("OCL Post-condition failed: careItems count mismatch.");
        }
    }

    public static void checkPolicyIdPre(String policyId) {
        if (policyId == null || policyId.isBlank()) {
            throw new IllegalArgumentException("OCL Pre-condition failed: policyId must not be blank.");
        }
    }

    public static void checkCarePlanInvariant(CarePlan plan) {
        if (plan.getCareItems().isEmpty()) {
            throw new IllegalStateException("OCL Invariant failed: CarePlan must have >= 1 CareItem.");
        }
        if (plan.getTotalPayable() < 0.0 || plan.getSelfPayBalance() < 0.0) {
            throw new IllegalStateException("OCL Invariant failed: amounts cannot be negative.");
        }
    }

    public static void checkInsurancePost(CarePlan plan, boolean approved) {
        if (approved && (!"APPROVED".equals(plan.getClaimStatus()) || plan.getSelfPayBalance() != 0.0)) {
            throw new IllegalStateException("OCL Post-condition failed for approved claim.");
        }
        if (!approved && (!"REJECTED".equals(plan.getClaimStatus())
                || Double.compare(plan.getSelfPayBalance(), plan.getTotalPayable()) != 0)) {
            throw new IllegalStateException("OCL Post-condition failed for rejected claim.");
        }
    }
}