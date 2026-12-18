/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.lhm.test;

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PracticeSystemTest {
    private PracticeBillingController controller;
    private CarePlan plan;

    @BeforeEach
    void setUp() {
        controller = new PracticeBillingController();
        Client seedClient = new Client("C-200", "Liam Clarke", "+44 7700 900222", "liam@example.co.uk");
        plan = new CarePlan("P-500", "V-500", seedClient, LocalDate.of(2026, 11, 29));
        controller.registerCarePlan(plan);
    }

    @Test
    void testPolymorphicCareItemFees() {
        CareItem consult = new ClinicalConsultation("1", "Consult", 50.0, "R-1", 30);
        CareItem proc = new ProcedureOrImmunisation("2", "Vaccine", 40.0, 1, 15.0);
        CareItem med = new PrescribedMedication("3", "Tablet", 20.0, "1x daily", true);

        assertEquals(70.0, consult.calculateFee(), 0.001);
        assertEquals(70.0, proc.calculateFee(), 0.001);
        assertEquals(19.0, med.calculateFee(), 0.001);
    }

    @Test
    void testApprovedClaimWithExternalLabIntegration() {
        controller.updateCarePlan("V-500", List.of(
                new ClinicalConsultation("1", "Consult", 100.0, "R-2", 15)
        ));
        controller.logExternalLabReferral("V-500",
                new ExternalLabReferral("R-1", "LAB-UK", "Blood Panel", 25.0));

        InsuranceSettlement validPolicy = new InsuranceSettlement("POL-1", "AXA", 100.0, 0.0, true);
        boolean approved = controller.validateInsuranceClaim("V-500", "POL-1", validPolicy);

        assertTrue(approved);
        assertEquals(125.0, plan.getTotalPayable(), 0.001);
        assertEquals("APPROVED", plan.getClaimStatus());
        assertEquals(0.0, plan.getSelfPayBalance(), 0.001);
    }

    @Test
    void testRejectedClaimFallsBackToSelfPay() {
        controller.updateCarePlan("V-500", List.of(
                new PrescribedMedication("1", "Antibiotic", 50.0, "BID", false)
        ));

        InsuranceSettlement inactivePolicy = new InsuranceSettlement("POL-OLD", "AXA", 80.0, 10.0, false);
        boolean approved = controller.validateInsuranceClaim("V-500", "POL-OLD", inactivePolicy);

        assertFalse(approved);
        assertEquals("REJECTED", plan.getClaimStatus());
        assertEquals(50.0, plan.getSelfPayBalance(), 0.001);
    }

    @Test
    void testOclPreconditionRejectsEmptyItems() {
        assertThrows(IllegalArgumentException.class,
                () -> controller.updateCarePlan("V-500", List.of()));
    }
}