package com.hospital.doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateDoctor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("===== UPDATE DOCTOR DETAILS =====");

            System.out.print("Enter Doctor ID: ");
            int doctorId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Doctor Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Specialization: ");
            String specialization = sc.nextLine();

            System.out.print("Enter New Phone Number: ");
            String phone = sc.nextLine();

            System.out.print("Enter New Experience: ");
            int experience = sc.nextInt();

            System.out.print("Is Doctor Available? (true/false): ");
            boolean available = sc.nextBoolean();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "UPDATE doctor SET "
                    + "doctor_name=?, specialization=?, phone=?, "
                    + "experience=?, available=? "
                    + "WHERE doctor_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setInt(4, experience);
            ps.setBoolean(5, available);
            ps.setInt(6, doctorId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor Updated Successfully!");
            } else {
                System.out.println("Doctor ID Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}