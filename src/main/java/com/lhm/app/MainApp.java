/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.app;

import com.lhm.bridge.InsuranceSettlement;
import com.lhm.controller.PracticeBillingController;
import com.lhm.model.CareItem;
import com.lhm.model.CarePlan;
import com.lhm.model.Client;
import com.lhm.model.ClinicalConsultation;
import com.lhm.model.ExternalLabReferral;
import com.lhm.model.PrescribedMedication;
import com.lhm.model.ProcedureOrImmunisation;
import java.time.LocalDate;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        Client client = new Client("C-101", "Amina Patel", "+44 7700 900111", "amina@example.co.uk");
        CarePlan plan = new CarePlan("P-201", "V-301", client, LocalDate.now());

        PracticeBillingController controller = new PracticeBillingController();
        controller.registerCarePlan(plan);

        List<CareItem> items = List.of(
                new ClinicalConsultation("I-1", "GP Consultation", 80.0, "R-04", 30),
                new ProcedureOrImmunisation("I-2", "Travel Vaccination", 60.0, 2, 25.0),
                new PrescribedMedication("I-3", "Amoxicillin Course", 30.0, "500mg TDS", true)
        );
        controller.updateCarePlan("V-301", items);

        controller.logExternalLabReferral("V-301",
                new ExternalLabReferral("LAB-1", "LP-LONDON", "Full Blood Count", 45.0));

        double total = controller.calculateBillingSummary("V-301");
        System.out.println("Total Payable: " + total);

        InsuranceSettlement insurer = new InsuranceSettlement("POL-889", "Bupa UK", 80.0, 20.0, true);
        boolean approved = controller.validateInsuranceClaim("V-301", "POL-889", insurer);
        System.out.println("Claim Approved: " + approved + " | Status: " + plan.getClaimStatus());
    }
}