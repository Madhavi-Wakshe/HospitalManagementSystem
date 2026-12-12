package com.hospital.patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.hospital.connection.DBConnection;

public class PatientRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     PATIENT REGISTRATION");
        System.out.println("================================");

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection failed!");
            sc.close();
            return;
        }

        try {

            String query = "INSERT INTO patient "
                + "(patient_name, age, gender, phone, address, disease) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, address);
            ps.setString(6, disease);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient Registered Successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Registration Failed!");
            e.printStackTrace();
        }

        
    }
}