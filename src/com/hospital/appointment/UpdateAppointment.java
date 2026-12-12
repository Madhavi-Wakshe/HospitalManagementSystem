package com.hospital.appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateAppointment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== UPDATE APPOINTMENT =====");

            System.out.print("Enter Appointment ID: ");
            int appointmentId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Appointment Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Is Appointment Confirmed? (true/false): ");
            boolean confirmed = sc.nextBoolean();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "UPDATE appointment SET appointment_date=?, is_confirmed=? "
                       + "WHERE appointment_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDate(1, java.sql.Date.valueOf(date));
            ps.setBoolean(2, confirmed);
            ps.setInt(3, appointmentId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Updated Successfully!");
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