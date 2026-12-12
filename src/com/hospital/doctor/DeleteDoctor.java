package com.hospital.doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteDoctor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== DELETE DOCTOR =====");

            System.out.print("Enter Doctor ID: ");
            int doctorId = sc.nextInt();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "DELETE FROM doctor WHERE doctor_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, doctorId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor Deleted Successfully!");
            } else {
                System.out.println("Doctor ID Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}