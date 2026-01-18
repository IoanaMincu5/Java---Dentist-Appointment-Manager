package service;

import domain.AbstractFilter;
import domain.Appointment;
import domain.Patient;
import repository.FilteredRepository;
import repository.IRepository;
import exception.ServiceException;
import filter.FilterAppointmentByDate;
import filter.FilterAppointmentByTime;
import exception.ValidationException;
import exception.AppointmentValidator;
import exception.IValidator;

import java.util.ArrayList;
import java.util.Collection;

public class AppointmentService  {
    private final IRepository <Appointment,Integer> appointmentsRepo;
    private final IRepository<Patient,Integer> patientsRepo;
    private final IValidator<Appointment> appointmentValidator;
    int id;

    public AppointmentService(IRepository <Appointment,Integer> appointmentsRepo, IRepository<Patient,Integer> patientsRepo, IValidator<Appointment> appointmentValidator) {
        this.appointmentsRepo = appointmentsRepo;
        this.patientsRepo = patientsRepo;
        this.appointmentValidator = appointmentValidator;
    }

    public Appointment addAppointment(int patientId, String date, String time) {
        try {
            patientsRepo.getById(patientId);
        } catch (ServiceException e) {
            throw new ServiceException("Cannot add appointment: Patient with ID " + patientId + " not found.");
        }

        Appointment ap = new Appointment(0, patientId, date, time);
        appointmentValidator.validate(ap);
        return this.appointmentsRepo.add(ap);
    }

    public boolean deleteAp(int id) {
        return appointmentsRepo.delete(id);
    }

    public ArrayList<Appointment> getAllAp() {
        Collection<Appointment> appointments= this.appointmentsRepo.getAll();
        return new ArrayList<>(appointments);
    }

    public int getSizeAp() {
        return appointmentsRepo.getSize();
    }

    public Appointment getAppointmentByID(int id) {
        return this.appointmentsRepo.getById(id);
    }

    public void updateByIDAp(int id, int patientId, String date, String time) {
        try {
            patientsRepo.getById(patientId);
        } catch (ServiceException e) {
            throw new ServiceException("Cannot update appointment: Patient with ID " + patientId + " not found.");
        }
        Appointment appointment = this.appointmentsRepo.getById(id);

        appointment.setPatientId(patientId);
        appointment.setDate(date);
        appointment.setTime(time);
        appointmentValidator.validate(appointment);
        this.appointmentsRepo.update(appointment);
    }

    public ArrayList<Appointment> findAppointmentsByDate(String date) {
        AbstractFilter<Appointment> filter = new FilterAppointmentByDate(date);

        IRepository<Appointment, Integer> filteredRepo = new FilteredRepository<>(this.appointmentsRepo, filter);
        Collection<Appointment> filteredAppointments = filteredRepo.getAll();

        return new ArrayList<>(filteredAppointments);
    }

    public ArrayList<Appointment> findAppointmentsByTime(String time) {
        AbstractFilter<Appointment> filter = new FilterAppointmentByTime(time);
        IRepository<Appointment, Integer> filteredRepo = new FilteredRepository<>(this.appointmentsRepo, filter);

        Collection<Appointment> filteredAppointments = filteredRepo.getAll();

        return new ArrayList<>(filteredAppointments);
    }

}
