package ui;
import service.AppointmentService;
import service.PatientService;
import service.ReportService;

import java.util.Scanner;

public class UI {
    private PatientUI patientUI;
    private AppointmentUI appointmentUI;
    private ReportUI reportUI;

    public Scanner scanner;

    public UI(PatientService patientService, AppointmentService appointmentService, ReportService reportService) {
        this.scanner = new Scanner(System.in);
        this.patientUI = new PatientUI(patientService, scanner);
        this.appointmentUI = new AppointmentUI(appointmentService, scanner);
        this.reportUI = new ReportUI(reportService, scanner);
    }

    public void run() {
        label:
        while (true) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    patientUI.run();
                    break;
                case "2":
                    appointmentUI.run();
                    break;
                case "3":
                    reportUI.run();
                    break;
                case "0":
                    System.out.println("bye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("----- Main Menu -----");
        System.out.println("1. Manage Patients");
        System.out.println("2. Manage Appointments");
        System.out.println("3. Manage Reports");
        System.out.println("0. Exit");
        System.out.println("----------------------");
    }
}