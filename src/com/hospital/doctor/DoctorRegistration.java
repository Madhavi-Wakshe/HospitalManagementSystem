package com.hospital.doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.hospital.connection.DBConnection;

public class DoctorRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("     DOCTOR REGISTRATION");
        System.out.println("==============================");

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Experience: ");
        int experience = Integer.parseInt(sc.nextLine());

        System.out.print("Is Doctor Available (true/false): ");
        boolean available = Boolean.parseBoolean(sc.nextLine());

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO doctor "
                    + "(doctor_name, specialization, phone, experience, available) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setInt(4, experience);
            ps.setBoolean(5, available);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Doctor Registered Successfully!");

            } else {

                System.out.println("Registration Failed!");

            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

       
    }
}