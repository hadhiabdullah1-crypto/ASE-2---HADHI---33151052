/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lhm.bridge;

import com.lhm.model.ExternalLabReferral;
import java.util.List;

public class ExternalLabCharge extends CarePlanCharge {
    private final List<ExternalLabReferral> referrals;

    public ExternalLabCharge(SettlementImplementor settlement, double baseAmount,
                             String description, List<ExternalLabReferral> referrals) {
        super(settlement, baseAmount, description);
        this.referrals = referrals;
    }

    public double getReferralFee() {
        double fee = 0.0;
        for (ExternalLabReferral ref : referrals) {
            fee += ref.getReferralFee();
        }
        return fee;
    }

    @Override
    public double calculateTotal() {
        return baseAmount + getReferralFee();
    }
}
