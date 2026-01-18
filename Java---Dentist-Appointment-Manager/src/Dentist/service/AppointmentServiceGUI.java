package service;

import domain.Appointment;
import domain.Patient;
import exception.IValidator;
import repository.IRepository;
import service.undo.ActionAdd;
import service.undo.ActionRemove;
import service.undo.ActionUpdate;
import service.undo.UndoRedoManager;

public class AppointmentServiceGUI extends AppointmentService {
    private final UndoRedoManager undoManager;
    private final IRepository<Appointment, Integer> repo;

    public AppointmentServiceGUI(IRepository<Appointment, Integer> repo, IRepository<Patient, Integer> patientRepo,
                                 IValidator<Appointment> validator, UndoRedoManager undoManager) {
        super(repo, patientRepo, validator);
        this.repo = repo;
        this.undoManager = undoManager;
    }

    @Override
    public Appointment addAppointment(int patientId, String date, String time) {
        Appointment a = super.addAppointment(patientId, date, time);
        if (undoManager != null) {
            undoManager.addAction(new ActionAdd<>(repo, a));
        }
        return a;
    }

    @Override
    public boolean deleteAp(int id) {
        Appointment a = repo.getById(id);
        boolean res = super.deleteAp(id);

        if (res && undoManager != null && a != null) {
            undoManager.addAction(new ActionRemove<>(repo, a));
        }
        return res;
    }

    @Override
    public void updateByIDAp(int id, int patientId, String date, String time) {
        Appointment existing = repo.getById(id);
        Appointment oldState = new Appointment(existing.getID(), existing.getPatientId(), existing.getDate(), existing.getTime());
        super.updateByIDAp(id, patientId, date, time);
        Appointment newState = new Appointment(id, patientId, date, time);

        if (undoManager != null) {
            undoManager.addAction(new ActionUpdate<>(repo, oldState, newState));
        }
    }
}