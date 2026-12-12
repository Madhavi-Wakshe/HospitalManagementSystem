
package com.hospital.billing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BillingRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== BILLING REGISTRATION =====");

            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt();

            System.out.print("Enter Consultation Fee: ");
            double consultationFee = sc.nextDouble();

            System.out.print("Enter Medicine Fee: ");
            double medicineFee = sc.nextDouble();

            double totalAmount = consultationFee + medicineFee;

            System.out.println("Total Amount: " + totalAmount);

            System.out.print("Payment Completed? (true/false): ");
            boolean paymentStatus = sc.nextBoolean();

            System.out.print("Enter Billing Date (YYYY-MM-DD): ");
            String billingDate = sc.next();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "INSERT INTO billing "
                    + "(patient_id, consultation_fee, medicine_fee, "
                    + "total_amount, payment_status, billing_date) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);
            ps.setDouble(2, consultationFee);
            ps.setDouble(3, medicineFee);
            ps.setDouble(4, totalAmount);
            ps.setBoolean(5, paymentStatus);
            ps.setDate(6, java.sql.Date.valueOf(billingDate));

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Billing Registered Successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}