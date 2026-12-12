package com.hospital.patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.hospital.connection.DBConnection;

public class UpdatePatient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE PATIENT =====");

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Address: ");
        String address = sc.nextLine();

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE patient SET phone=?, address=? WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, phone);
            ps.setString(2, address);
            ps.setInt(3, id);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Patient Updated Successfully!");

            } else {

                System.out.println("Patient Not Found!");

            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        
    }
}