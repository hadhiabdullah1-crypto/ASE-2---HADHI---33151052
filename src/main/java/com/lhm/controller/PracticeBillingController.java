/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.controller;

import com.lhm.bridge.CarePlanCharge;
import com.lhm.bridge.ExternalLabCharge;
import com.lhm.bridge.SelfPaySettlement;
import com.lhm.bridge.SettlementImplementor;
import com.lhm.bridge.StandardCareCharge;
import com.lhm.model.CareItem;
import com.lhm.model.CarePlan;
import com.lhm.model.ExternalLabReferral;
import com.lhm.validation.OclConstraints;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PracticeBillingController {
    private final Map<String, CarePlan> plansByVisitId = new HashMap<>();

    public void registerCarePlan(CarePlan plan) {
        plansByVisitId.put(plan.getVisitId(), plan);
    }

    public CarePlan getPlanByVisitId(String visitId) {
        CarePlan plan = plansByVisitId.get(visitId);
        if (plan == null) {
            throw new IllegalArgumentException("Unknown visitId: " + visitId);
        }
        return plan;
    }

    public void updateCarePlan(String visitId, List<CareItem> items) {
        OclConstraints.checkUpdateCarePlanPre(visitId, items);
        CarePlan plan = getPlanByVisitId(visitId);
        int previousCount = plan.getCareItems().size();

        for (CareItem item : items) {
            plan.addCareItem(item);
        }

        OclConstraints.checkUpdateCarePlanPost(plan, items, previousCount);
    }

    public double logExternalLabReferral(String visitId, ExternalLabReferral referral) {
        CarePlan plan = getPlanByVisitId(visitId);
        plan.addLabReferral(referral);
        return referral.getReferralFee();
    }

    public double calculateBillingSummary(String visitId) {
        CarePlan plan = getPlanByVisitId(visitId);
        double subtotal = plan.computeItemsSubtotal();
        double referralTotal = 0.0;
        for (ExternalLabReferral ref : plan.getLabReferrals()) {
            referralTotal += ref.getReferralFee();
        }
        double total = subtotal + referralTotal;
        plan.setTotalPayable(total);
        OclConstraints.checkCarePlanInvariant(plan);
        return total;
    }

    public boolean validateInsuranceClaim(String visitId, String policyId,
                                          SettlementImplementor implementor) {
        OclConstraints.checkPolicyIdPre(policyId);
        CarePlan plan = getPlanByVisitId(visitId);
        double total = calculateBillingSummary(visitId);

        CarePlanCharge charge = plan.getLabReferrals().isEmpty()
                ? new StandardCareCharge(implementor, total, "Care Plan " + plan.getPlanId())
                : new ExternalLabCharge(implementor, total, "Care Plan + Lab " + plan.getPlanId(),
                        plan.getLabReferrals());

        boolean approved = charge.processSettlement(plan.getPlanId(), policyId);
        if (approved) {
            plan.setClaimStatus("APPROVED");
            plan.setSelfPayBalance(0.0);
        } else {
            plan.setClaimStatus("REJECTED");
            plan.setSelfPayBalance(total);
            new SelfPaySettlement(plan.getClient().getFullName(), 0.0)
                    .settleAmount(plan.getPlanId(), total);
        }
        OclConstraints.checkInsurancePost(plan, approved);
        return approved;
    }
}