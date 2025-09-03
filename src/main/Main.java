package main;

import dao.PatientDAO;
import java.util.List;
import java.util.Scanner;
import model.Patient;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientDAO patientDAO = new PatientDAO();

        while (true) {
            System.out.println("Welcome to the Hospital Management System!");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Delete Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Search Patient");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:  // Add Patient
                    System.out.println("Enter patient name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter age:");
                    int age = scanner.nextInt();
                    scanner.nextLine(); // Consume newline character
                    System.out.println("Enter gender:");
                    String gender = scanner.nextLine();
                    System.out.println("Enter disease:");
                    String disease = scanner.nextLine();
                    System.out.println("Enter contact number:");
                    String contact = scanner.nextLine();

                    Patient patient = new Patient(name, age, gender, disease, contact);
                    if (patientDAO.addPatient(patient)) {
                        System.out.println("Patient added successfully.");
                    } else {
                        System.out.println("Error adding patient.");
                    }
                    break;

                case 2:  // View Patients
                    List<Patient> patients = patientDAO.getAllPatients();
                    if (patients.isEmpty()) {
                        System.out.println("No patients found.");
                    } else {
                        for (Patient p : patients) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:  // Delete Patient
                    System.out.println("Enter patient ID to delete:");
                    int patientIdToDelete = scanner.nextInt();
                    if (patientDAO.deletePatient(patientIdToDelete)) {
                        System.out.println("Patient deleted successfully.");
                    } else {
                        System.out.println("Error deleting patient.");
                    }
                    break;

                case 4:  // Update Patient
                    System.out.println("Enter patient ID to update:");
                    int patientIdToUpdate = scanner.nextInt();
                    scanner.nextLine(); // Consume newline character
                    System.out.println("Enter new name:");
                    String updatedName = scanner.nextLine();
                    System.out.println("Enter new age:");
                    int updatedAge = scanner.nextInt();
                    scanner.nextLine(); // Consume newline character
                    System.out.println("Enter new gender:");
                    String updatedGender = scanner.nextLine();
                    System.out.println("Enter new disease:");
                    String updatedDisease = scanner.nextLine();
                    System.out.println("Enter new contact number:");
                    String updatedContact = scanner.nextLine();

                    Patient updatedPatient = new Patient(patientIdToUpdate, updatedName, updatedAge, updatedGender, updatedDisease, updatedContact);
                    if (patientDAO.updatePatient(updatedPatient)) {
                        System.out.println("Patient information updated successfully.");
                    } else {
                        System.out.println("Error updating patient information.");
                    }
                    break;

                case 5:  
                    System.out.println("Enter patient name or disease to search:");
                    String searchTerm = scanner.nextLine();
                    List<Patient> searchResults = patientDAO.searchPatients(searchTerm);
                    if (searchResults.isEmpty()) {
                        System.out.println("No patients found.");
                    } else {
                        for (Patient p : searchResults) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 6:  
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
