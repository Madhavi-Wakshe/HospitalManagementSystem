package com.hospital.appointment;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;

import com.hospital.connection.DBConnection;

public class AppointmentRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== APPOINTMENT REGISTRATION =====");

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "INSERT INTO appointment "
                   + "(patient_id, doctor_id, appointment_date) "
                   + "VALUES (?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            if (con != null) {

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, patientId);
                ps.setInt(2, doctorId);
                ps.setDate(3, Date.valueOf(date));

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Appointment Booked Successfully!");
                }

                ps.close();
                con.close();

            } else {
                System.out.println("Database Connection Failed!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        
    }
}