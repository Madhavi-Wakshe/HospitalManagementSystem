package com.hospital.appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class CancelAppointment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== CANCEL APPOINTMENT =====");

            System.out.print("Enter Appointment ID: ");
            int appointmentId = sc.nextInt();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "DELETE FROM appointment WHERE appointment_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, appointmentId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Cancelled Successfully!");
            } else {
                System.out.println("Appointment ID Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}