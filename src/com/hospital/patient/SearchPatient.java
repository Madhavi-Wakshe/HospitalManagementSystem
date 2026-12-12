package com.hospital.patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.hospital.connection.DBConnection;

public class SearchPatient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SEARCH PATIENT =====");

        System.out.print("Enter Patient ID: ");

        int id = sc.nextInt();

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM patient WHERE patient_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Patient Found!");

                System.out.println("Patient ID: " + rs.getInt("patient_id"));

                System.out.println("Name: " + rs.getString("patient_name"));

                System.out.println("Age: " + rs.getInt("age"));

                System.out.println("Gender: " + rs.getString("gender"));

                System.out.println("Phone: " + rs.getString("phone"));

                System.out.println("Address: " + rs.getString("address"));

                System.out.println("Disease: " + rs.getString("disease"));

            } else {

                System.out.println("Patient Not Found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

       
    }
}