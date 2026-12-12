package com.hospital.patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.hospital.connection.DBConnection;

public class ViewPatient {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM patient";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("===== PATIENT DETAILS =====");

            while (rs.next()) {

                System.out.println("Patient ID: " + rs.getInt("patient_id"));

                System.out.println("Name: " + rs.getString("patient_name"));

                System.out.println("Age: " + rs.getInt("age"));

                System.out.println("Gender: " + rs.getString("gender"));

                System.out.println("Phone: " + rs.getString("phone"));

                System.out.println("Address: " + rs.getString("address"));

                System.out.println("Disease: " + rs.getString("disease"));

                System.out.println("----------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}