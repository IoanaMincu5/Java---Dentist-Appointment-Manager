import domain.Appointment;
import domain.Patient;
import exception.IValidator;
import exception.PatientValidator;
import exception.AppointmentValidator;
import repository.*;
import service.AppointmentService;
import service.PatientService;
import service.ReportService;
import ui.UI;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Main {

    public static void main(String[] args) {
        try {
            Properties properties = new Properties();
            properties.load(new FileReader("settings.properties"));

            String repoType = properties.getProperty("Repository");
            String location = properties.getProperty("Location");
            String patientsFile = properties.getProperty("Patients");
            String appointmentsFile = properties.getProperty("Appointments");

            IRepository<Patient, Integer> patientRepo;
            IRepository<Appointment, Integer> appointmentRepo;

            if ("binary".equalsIgnoreCase(repoType)) {
                System.out.println("Using binary file repositories.");
                patientRepo = new BinaryRepo<>(patientsFile);
                appointmentRepo = new BinaryRepo<>(appointmentsFile);
            } else if("database".equalsIgnoreCase(repoType)) {
                System.out.println("Using database file repositories.");
                patientRepo = new PatientDBRepo(location);
                appointmentRepo = new AppointmentDBRepo(location);
            }else if("json".equalsIgnoreCase(repoType)) {
                System.out.println("Using json file repositories.");
                patientRepo = new JsonRepo<>(patientsFile, Patient.class);
                appointmentRepo = new JsonRepo<>(appointmentsFile, Appointment.class);
            }else if("xml".equalsIgnoreCase(repoType)) {
                System.out.println("Using xml file repositories.");
                patientRepo = new XmlRepo<>(patientsFile, Patient.class);
                appointmentRepo = new XmlRepo<>(appointmentsFile, Appointment.class);
            } else {
                System.out.println("Using text file repositories.");
                patientRepo = new PatientFileRepo(patientsFile);
                appointmentRepo = new AppointmentFileRepo(appointmentsFile);
            }

            IValidator<Patient> patientValidator = new PatientValidator();
            PatientService patientService = new PatientService(patientRepo, patientValidator,  appointmentRepo);

            IValidator<Appointment> appointmentValidator = new AppointmentValidator();
            AppointmentService appointmentService = new AppointmentService(appointmentRepo, patientRepo, appointmentValidator);
            ReportService reportService = new ReportService(patientRepo, appointmentRepo);
            UI console = new UI(patientService, appointmentService, reportService);
            console.run();

        } catch (IOException e) {
            System.err.println("Error reading settings.properties: " + e.getMessage());
        }
    }
}