/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymfitnesscenter;

/**
 *
 * @author ehboi
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PaymentOperations {
    private final List<ProcessPayment> paymentRecords = new ArrayList<>();

    // Method to validate the payment amount is positive
    public boolean validatePayment(ProcessPayment payment) {
        boolean valid = payment != null && Double.isFinite(payment.getAmount())
                && payment.getAmount() > 0;
        System.out.println(valid ? "Payment is valid." : "Invalid payment amount.");
        return valid;
    }

    // Method to store a payment record in the system
    public void storePaymentRecord(ProcessPayment payment) {
        if (validatePayment(payment)) {
            boolean duplicateId = paymentRecords.stream()
                    .anyMatch(record -> record.getPaymentID() == payment.getPaymentID());
            if (duplicateId) {
                throw new IllegalArgumentException(
                        "A payment with ID " + payment.getPaymentID() + " already exists.");
            }
            paymentRecords.add(payment);
            System.out.println("Payment ID " + payment.getPaymentID() + " stored successfully.");
        } else {
            System.out.println("Payment was not stored due to invalid data.");
        }
    }

    // Optional helper
    public List<ProcessPayment> getAllPayments() {
        return Collections.unmodifiableList(paymentRecords);
    }
}
