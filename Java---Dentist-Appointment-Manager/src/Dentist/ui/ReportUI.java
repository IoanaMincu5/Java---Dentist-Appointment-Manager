package ui;

import domain.Appointment;
import domain.Patient;
import service.ReportService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ReportUI {
    private final ReportService reportService;
    private final Scanner scanner;

    public ReportUI(ReportService reportService, Scanner scanner) {
        this.reportService = reportService;
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            printMenu();
            System.out.print("Choose a report: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    runReportAppointmentsForPatient();
                    break;
                case "2":
                    runReportPatientPhone();
                    break;
                case "3":
                    runReportAppointmentsAtTime();
                    break;
                case "4":
                    runReportPatientsSorted();
                    break;
                case "5":
                    runReportAppointmentsCount();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option!");
                    break;
            }
        }
    }

    private void printMenu() {
        System.out.println("--- Reports Menu ---");
        System.out.println("1. Appointments for a patient");
        System.out.println("2. Patient phone number (by ID)");
        System.out.println("3. Appointments at a specific time");
        System.out.println("4. Patients sorted alphabetically");
        System.out.println("5. Appointment count per patient");
        System.out.println("0. Back");
        System.out.println("--------------------");
    }

    private void runReportAppointmentsForPatient() {
        System.out.print("Enter Patient ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            List<Appointment> list = reportService.getAppointmentsForPatient(id);
            if (list.isEmpty()) {
                System.out.println("No appointments found for this patient.");
            } else {
                list.forEach(System.out::println);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        }
    }

    private void runReportPatientPhone() {
        System.out.print("Enter Patient ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            String phone = reportService.getPatientPhoneNumber(id);
            System.out.println("Phone Number: " + phone);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        }
    }

    private void runReportAppointmentsAtTime() {
        System.out.print("Enter time (HH:MM): ");
        String time = scanner.nextLine();
        List<Appointment> list = reportService.getAppointmentsAtTime(time);

        if (list.isEmpty()) {
            System.out.println("No appointments found at " + time);
        } else {
            System.out.println("--- Appointments at " + time + " ---");
            list.forEach(System.out::println);
        }
    }

    private void runReportPatientsSorted() {
        List<Patient> list = reportService.getPatientsSortedByName();

        if (list.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            System.out.println("--- Patients (Alphabetical) ---");
            list.forEach(p -> System.out.println(p.getName() + " (ID: " + p.getID() + ")"));
        }
    }

    private void runReportAppointmentsCount() {
        Map<String, Long> stats = reportService.getAppointmentsCountPerPatient();
        System.out.println("Appointment Statistics:");
        stats.forEach((name, count) -> System.out.println(name + ": " + count + " appointments"));
    }
}