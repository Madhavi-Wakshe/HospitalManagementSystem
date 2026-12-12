package com.hospital.billing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewBilling {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "SELECT * FROM billing";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== BILLING DETAILS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nBill ID: " + rs.getInt("bill_id"));
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                System.out.println("Medicine Fee: " + rs.getDouble("medicine_fee"));
                System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                System.out.println("Payment Status: " + rs.getBoolean("payment_status"));
                System.out.println("Billing Date: " + rs.getDate("billing_date"));
            }

            if (!found) {
                System.out.println("No Billing Records Found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}