package ui;

import domain.Appointment;
import service.AppointmentService;
import exception.ServiceException;
import java.util.List;
import java.util.Scanner;

public class AppointmentUI {
    private final AppointmentService appointmentService;
    private final Scanner scanner;

    public AppointmentUI(AppointmentService appointmentService, Scanner scanner) {
        this.appointmentService = appointmentService;
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            printAppointmentMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addAppointment();
                    break;
                case "2":
                    updateAppointment();
                    break;
                case "3":
                    viewAllAppointments();
                    break;
                case "4":
                    deleteAppointment();
                    break;
                case "5":
                    filterAppointmentsByDate();
                    break;
                case "6":
                    filterAppointmentsByTime();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void printAppointmentMenu() {
        System.out.println("--- Appointment Management ---");
        System.out.println("1. Add Appointment");
        System.out.println("2. Update Appointment");
        System.out.println("3. View All Appointments");
        System.out.println("4. Delete Appointment");
        System.out.println("5. Filter Appointments by date");
        System.out.println("6. Filter Appointments by time");
        System.out.println("0. Back to Main Menu");
        System.out.println("-------------------------------");
    }

    private void addAppointment() {
        try {
            System.out.print("Enter Patient ID for the appointment: ");
            int patientId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Date (e.g., DD.MM.YYYY): ");
            String date = scanner.nextLine();
            System.out.print("Enter Time (e.g., HH:MM): ");
            String time = scanner.nextLine();
            appointmentService.addAppointment(patientId, date, time);
            System.out.println("Appointment added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid ID.");
        } catch (ServiceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateAppointment() {
        try {
            System.out.print("Enter Appointment ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter new Patient ID: ");
            int patientId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter new Date: ");
            String date = scanner.nextLine();
            System.out.print("Enter new Time: ");
            String time = scanner.nextLine();
            appointmentService.updateByIDAp(id, patientId, date, time);
            System.out.println("Appointment updated successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid IDs.");
        } catch (ServiceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteAppointment() {
        try {
            System.out.print("Enter Appointment ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            appointmentService.deleteAp(id);
            System.out.println("Appointment deleted successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numerical ID.");
        } catch (ServiceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllAppointments() {
        List<Appointment> allAppointments = appointmentService.getAllAp();
        if (allAppointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            System.out.println("--- All Appointments ---");
            allAppointments.forEach(System.out::println);
        }
    }

    private void filterAppointmentsByDate() {
        System.out.print("Enter the exact date to search for (e.g., DD.MM.YYYY): ");
        String date = scanner.nextLine();

        List<Appointment> results = appointmentService.findAppointmentsByDate(date);

        if (results.isEmpty()) {
            System.out.println("No appointments found for the specified date.");
        } else {
            System.out.println("--- Filter Results ---");
            results.forEach(System.out::println);
        }
    }

    private void filterAppointmentsByTime() {
        System.out.print("Enter the exact time to search for (e.g., HH:MM): ");
        String time = scanner.nextLine();
        List<Appointment> results = appointmentService.findAppointmentsByTime(time);
        if (results.isEmpty()) {
            System.out.println("No appointments found for the specified time.");
        } else {
            System.out.println("--- Filter Results ---");
            results.forEach(System.out::println);
        }
    }
}