package com.hospital.main;

import java.util.Scanner;

import com.hospital.patient.*;
import com.hospital.doctor.*;
import com.hospital.appointment.*;
import com.hospital.billing.*;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Patient Registration");
            System.out.println("2. View Patient");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");

            System.out.println("\n6. Doctor Registration");
            System.out.println("7. View Doctor");
            System.out.println("8. Search Doctor");
            System.out.println("9. Update Doctor");
            System.out.println("10. Delete Doctor");

            System.out.println("\n11. Book Appointment");
            System.out.println("12. View Appointment");
            System.out.println("13. Update Appointment");
            System.out.println("14. Cancel Appointment");

            System.out.println("\n15. Generate Bill");
            System.out.println("16. View Billing Details");

            System.out.println("17. Exit");

            System.out.println("================================");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    PatientRegistration.main(args);
                    break;

                case 2:
                    ViewPatient.main(args);
                    break;

                case 3:
                    SearchPatient.main(args);
                    break;

                case 4:
                    UpdatePatient.main(args);
                    break;

                case 5:
                    DeletePatient.main(args);
                    break;

                case 6:
                    DoctorRegistration.main(args);
                    break;

                case 7:
                    ViewDoctor.main(args);
                    break;

                case 8:
                    SearchDoctor.main(args);
                    break;

                case 9:
                    UpdateDoctor.main(args);
                    break;

                case 10:
                    DeleteDoctor.main(args);
                    break;

                case 11:
                    AppointmentRegistration.main(args);
                    break;

                case 12:
                    ViewAppointment.main(args);
                    break;

                case 13:
                    UpdateAppointment.main(args);
                    break;

                case 14:
                    CancelAppointment.main(args);
                    break;

                case 15:
                    BillingRegistration.main(args);
                    break;

                case 16:
                    ViewBilling.main(args);
                    break;

                case 17:
                    System.out.println("Thank You!");
                    System.out.println("Hospital Management System Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 17);

        sc.close();
    }
}