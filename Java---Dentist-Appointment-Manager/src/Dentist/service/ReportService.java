package service;
import domain.Patient;
import domain.Appointment;
import repository.IRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {
    private final IRepository<Patient, Integer> patientRepo;
    private final IRepository<Appointment, Integer> appointmentRepo;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public ReportService(IRepository<Patient, Integer> patientRepo, IRepository<Appointment, Integer> appointmentRepo) {
        this.patientRepo = patientRepo;
        this.appointmentRepo = appointmentRepo;
    }

    public List<Appointment> getAppointmentsForPatient(int patientId) {
        return appointmentRepo.getAll().stream()
                .filter(a -> a.getPatientId() == patientId)
                .collect(Collectors.toList());
    }

    public String getPatientPhoneNumber(int patientId) {
        return patientRepo.getAll().stream()
                .filter(p -> p.getID() == patientId)
                .map(Patient::getTelephoneNumber)
                .findFirst()
                .orElse("Patient not found");
    }

    public List<Appointment> getAppointmentsAtTime(String time) {
        return appointmentRepo.getAll().stream()
                .filter(a -> a.getTime().equals(time))
                .collect(Collectors.toList());
    }

    public List<Patient> getPatientsSortedByName() {
        return patientRepo.getAll().stream()
                .sorted((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()))
                .collect(Collectors.toList());
    }

    public Map<String,Long> getAppointmentsCountPerPatient(){
        return appointmentRepo.getAll().stream()
                .collect(Collectors.groupingBy(
                        a->{
                            Patient p = patientRepo.getById(a.getPatientId());
                            return p != null ? p.getName() : "Deleted patient";
                        },
                        Collectors.counting()
                ));
    }


}
