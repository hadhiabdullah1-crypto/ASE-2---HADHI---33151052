/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lhm.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Client {
    private final String clientId;
    private final String fullName;
    private final String phoneNumber;
    private final String email;
    private final List<String> clinicalHistory = new ArrayList<>();

    public Client(String clientId, String fullName, String phoneNumber, String email) {
        this.clientId = clientId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getClientId() {
        return clientId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void addClinicalNote(String note) {
        if (note != null && !note.isBlank()) {
            clinicalHistory.add(note);
        }
    }

    public List<String> getClinicalHistory() {
        return Collections.unmodifiableList(clinicalHistory);
    }
}