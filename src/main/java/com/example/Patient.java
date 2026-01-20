package com.example;

// [B]03.10
import java.util.*;

public class Patient {
    private final String name;
    private final String phone;
    private final int cardNumber;
    private final String diagnosis;

    public Patient(String name, String phone, int cardNumber, String diagnosis) {
        this.name = name;
        this.phone = phone;
        this.cardNumber = cardNumber;
        this.diagnosis = diagnosis;
    }

    public String getName() { return name; }
    public int getCardNumber() { return cardNumber; }
    public String getDiagnosis() { return diagnosis; }

    public static Patient[] byDiagnosis(Patient[] arr, String d) {
        return Arrays.stream(arr)
                .filter(p -> p.diagnosis.equals(d))
                .toArray(Patient[]::new);
    }

    public static Patient[] byCardInterval(Patient[] arr, int from, int to) {
        return Arrays.stream(arr)
                .filter(p -> p.cardNumber >= from && p.cardNumber <= to)
                .sorted(Comparator.comparing(Patient::getName))
                .toArray(Patient[]::new);
    }
}
