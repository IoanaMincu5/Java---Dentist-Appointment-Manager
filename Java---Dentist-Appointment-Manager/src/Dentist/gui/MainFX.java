package gui;

import domain.Appointment;
import domain.Patient;
import exception.AppointmentValidator;
import exception.IValidator;
import exception.PatientValidator;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import repository.*;
import service.*;
import service.undo.UndoRedoManager;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        try {
            Properties properties = new Properties();
            try (FileReader reader = new FileReader("settings.properties")) {
                properties.load(reader);
            } catch (IOException e) {
                System.out.println("Warning: Could not read settings.properties.");
            }

            String repoType = properties.getProperty("Repository", "text");
            String location = properties.getProperty("Location", "dentist.db");
            String patientsFile = properties.getProperty("Patients", "patients.txt");
            String appointmentsFile = properties.getProperty("Appointments", "appointments.txt");

            IRepository<Patient, Integer> patientRepo;
            IRepository<Appointment, Integer> appointmentRepo;

            if ("binary".equalsIgnoreCase(repoType)) {
                patientRepo = new BinaryRepo<>(patientsFile);
                appointmentRepo = new BinaryRepo<>(appointmentsFile);
            } else if ("database".equalsIgnoreCase(repoType)) {
                patientRepo = new PatientDBRepo(location);
                appointmentRepo = new AppointmentDBRepo(location);
            } else if ("json".equalsIgnoreCase(repoType)) {
                patientRepo = new JsonRepo<>(patientsFile, Patient.class);
                appointmentRepo = new JsonRepo<>(appointmentsFile, Appointment.class);
            } else if ("xml".equalsIgnoreCase(repoType)) {
                patientRepo = new XmlRepo<>(patientsFile, Patient.class);
                appointmentRepo = new XmlRepo<>(appointmentsFile, Appointment.class);
            } else {
                patientRepo = new PatientFileRepo(patientsFile);
                appointmentRepo = new AppointmentFileRepo(appointmentsFile);
            }

            IValidator<Patient> patientValidator = new PatientValidator();
            IValidator<Appointment> appointmentValidator = new AppointmentValidator();
            ReportService reportService = new ReportService(patientRepo, appointmentRepo);
            UndoRedoManager undoManager = new UndoRedoManager();
            PatientService patientService=new PatientServiceGUI(patientRepo,patientValidator,appointmentRepo,undoManager);
            AppointmentService appointmentService=new AppointmentServiceGUI(appointmentRepo,patientRepo,appointmentValidator,undoManager);


            FXMLLoader loader = new FXMLLoader(getClass().getResource("dentist_ui.fxml"));
            Parent root = loader.load();

            ClinicController controller = loader.getController();
            controller.setServices(patientService, appointmentService, reportService, undoManager, patientRepo, appointmentRepo);

            Scene scene = new Scene(root);
            stage.setTitle("Dentist Appointment Manager (FXML)");
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error starting app: " + e.getMessage());
            alert.show();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}