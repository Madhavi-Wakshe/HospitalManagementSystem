package com.hospital.patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.hospital.connection.DBConnection;

public class DeletePatient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("       DELETE PATIENT");
        System.out.println("==============================");

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        try {

            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM patient WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Patient Deleted Successfully!");

            } else {

                System.out.println("Patient Not Found!");

            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error Occurred!");
            e.printStackTrace();

        }

        
    }
}