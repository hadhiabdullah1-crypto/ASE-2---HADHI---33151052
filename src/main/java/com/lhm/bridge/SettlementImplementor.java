/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lhm.bridge;

public interface SettlementImplementor {
    boolean verifyEligibility(String planId, String policyId);
    void settleAmount(String planId, double amount);
}
