package com.hospital.doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchDoctor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("===== SEARCH DOCTOR BY SPECIALIZATION =====");

            System.out.print("Enter Specialization: ");
            String specialization = sc.nextLine();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "SELECT * FROM doctor WHERE specialization LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + specialization + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("-----------------------------");

                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Doctor Name: " + rs.getString("doctor_name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Experience: " + rs.getInt("experience"));
                System.out.println("Available: " + rs.getBoolean("available"));
            }

            if (!found) {
                System.out.println("No Doctor Found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}