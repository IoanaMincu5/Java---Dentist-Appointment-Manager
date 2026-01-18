package service;

import domain.AbstractFilter;
import domain.Patient;
import domain.Appointment;
import filter.FilterPatientByEmail;
import filter.FilterPatientByName;
import repository.FilteredRepository;
import repository.IRepository;
import exception.IValidator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PatientService {
    private final IRepository <Patient,Integer> patientsRepo;
    private final IRepository<Appointment,Integer> appointmentsRepo;
    private final IValidator <Patient> patientValidator;

    public PatientService(IRepository<Patient, Integer> patientsRepo, IValidator<Patient> patientValidator, IRepository<Appointment, Integer> appointmentsRepo) {
        this.patientsRepo = patientsRepo;
        this.appointmentsRepo = appointmentsRepo;
        this.patientValidator = patientValidator;
    }


    public Patient addPatient(String name, String email, String telephoneNumber) {
        Patient p = new Patient(name,email,telephoneNumber);
        patientValidator.validate(p);
        return this.patientsRepo.add(p);
    }

    public boolean deletePatient(int id) {
        Iterable<Appointment> allApointments=appointmentsRepo.getAll();
        List<Integer> appointmentsToDelete=new ArrayList<>();
        for(Appointment a:allApointments){
            if(a.getPatientId()==id){
                appointmentsToDelete.add(a.getID());
            }
        }
        for(Integer aId:appointmentsToDelete){
            appointmentsRepo.delete(aId);
        }
        return patientsRepo.delete(id);
    }

    public ArrayList<Patient> getAll() {
        Collection<Patient> patients= this.patientsRepo.getAll();
        return new ArrayList<>(patients);
    }

    public int getSize() {
        return patientsRepo.getSize();
    }

    public Patient getPatientByID(int id) {
        return this.patientsRepo.getById(id);
    }

    public void updateByIDPatient(int id, String name, String email, String telephoneNumber) {
        Patient patient = this.patientsRepo.getById(id);
        patient.setName(name);
        patient.setEmail(email);
        patient.setTelephoneNumber(telephoneNumber);
        patientValidator.validate(patient);
        this.patientsRepo.update(patient);

    }

    public ArrayList<Patient> filterPatientByName(String name) {
        AbstractFilter<Patient> filter=new FilterPatientByName(name);
        IRepository<Patient,Integer> filteredRepo=new FilteredRepository<>(this.patientsRepo,filter);
        Collection<Patient> filteredPatients= filteredRepo.getAll();

        return new ArrayList<>(filteredPatients);
    }

    public ArrayList<Patient> filterPatientByEmail(String email) {
        AbstractFilter<Patient> filter=new FilterPatientByEmail(email);
        IRepository<Patient,Integer> filteredRepo=new FilteredRepository<>(this.patientsRepo,filter);
        Collection<Patient> filteredPatients= filteredRepo.getAll();

        return new ArrayList<>(filteredPatients);
    }


}
