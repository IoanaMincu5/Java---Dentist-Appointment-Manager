package ui;

import domain.Patient;
import service.PatientService;
import exception.ServiceException;
import java.util.List;
import java.util.Scanner;

public class PatientUI {
    private PatientService patientService;
    private Scanner scanner;

    public PatientUI(PatientService patientService, Scanner scanner) {
        this.patientService = patientService;
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            printPatientMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addPatient();
                    break;
                case "2":
                    updatePatient();
                    break;
                case "3":
                    viewAllPatients();
                    break;
                case "4":
                    deletePatient();
                    break;
                case "5":
                    filterPatientsByName();
                    break;
                case "6":
                    filterPatientsByEmail();
                    break;
                case "0":
                    return;
                default: System.out.println("Invalid choice. Please try again."); break;
            }
        }
    }

    private void printPatientMenu() {
        System.out.println("--- Patient Management ---");
        System.out.println("1. Add Patient");
        System.out.println("2. Update Patient");
        System.out.println("3. View All Patients");
        System.out.println("4. Delete Patient");
        System.out.println("5. Filter Patients by name");
        System.out.println("6. Filter Patients by email");
        System.out.println("0. Back to Main Menu");
        System.out.println("----------------------------");
    }

    private void addPatient() {
        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter Phone Number: ");
            String phone = scanner.nextLine();
            patientService.addPatient(name, email, phone);
            System.out.println("Patient added successfully!");
        } catch (ServiceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updatePatient() {
        try {
            System.out.print("Enter Patient ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter new Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter new Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter new Phone Number: ");
            String phone = scanner.nextLine();
            patientService.updateByIDPatient(id, name, email, phone);
            System.out.println("Patient updated successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid ID.");
        } catch (ServiceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deletePatient() {
        try {
            System.out.print("Enter Patient ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            patientService.deletePatient(id);
            System.out.println("Patient deleted successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid ID.");
        } catch (ServiceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllPatients() {
        List<Patient> allPatients = patientService.getAll();
        if (allPatients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            System.out.println("--- All Patients ---");
            allPatients.forEach(System.out::println);
        }
    }

    private void filterPatientsByName() {
        System.out.print("Enter the name to search for: ");
        String nameSubstring = scanner.nextLine();

        List<Patient> results = patientService.filterPatientByName(nameSubstring);

        if (results.isEmpty()) {
            System.out.println("No patients found matching the criteria.");
        } else {
            System.out.println("--- Filter Results ---");
            results.forEach(System.out::println);
        }
    }

    private void filterPatientsByEmail() {
        System.out.print("Enter the email to search for: ");
        String emailSubstring = scanner.nextLine();

        List<Patient> results = patientService.filterPatientByEmail(emailSubstring);
        if (results.isEmpty()) {
            System.out.println("No patients found matching the criteria.");
        } else  {
            System.out.println("--- Filter Results ---");
            results.forEach(System.out::println);
        }
    }
}