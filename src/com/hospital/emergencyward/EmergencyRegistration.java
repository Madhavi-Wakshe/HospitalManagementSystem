
package com.hospital.emergencyward;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmergencyRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("===== EMERGENCY WARD REGISTRATION =====");

            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Emergency Type: ");
            String emergencyType = sc.nextLine();

            System.out.print("Enter Ward Number: ");
            int wardNumber = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Admission Date (YYYY-MM-DD): ");
            String admissionDate = sc.nextLine();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/hospital_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "123456789"
            );

            System.out.println("Database Connected Successfully!");

            String sql = "INSERT INTO emergency_ward "
                    + "(patient_id, emergency_type, ward_number, admission_date) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);
            ps.setString(2, emergencyType);
            ps.setInt(3, wardNumber);
            ps.setDate(4, java.sql.Date.valueOf(admissionDate));

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Emergency Registration Successful!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

       
    }
}