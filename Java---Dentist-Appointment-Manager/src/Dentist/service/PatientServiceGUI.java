package service;

import domain.Patient;
import domain.Appointment;
import exception.IValidator;
import repository.IRepository;
import service.undo.ActionAdd;
import service.undo.ActionRemove;
import service.undo.ActionUpdate;
import service.undo.UndoRedoManager;

public class PatientServiceGUI extends PatientService {
    private final UndoRedoManager undoManager;
    private final IRepository<Patient, Integer> repo;

    public PatientServiceGUI(IRepository<Patient, Integer> repo, IValidator<Patient> validator,
                             IRepository<Appointment, Integer> appRepo, UndoRedoManager undoManager) {
        super(repo, validator, appRepo);
        this.repo = repo;
        this.undoManager = undoManager;
    }

    @Override
    public Patient addPatient(String name, String email, String telephoneNumber) {
        Patient p = super.addPatient(name, email, telephoneNumber);

        if (undoManager != null) {
            undoManager.addAction(new ActionAdd<>(repo, p));
        }
        return p;
    }

    @Override
    public boolean deletePatient(int id) {
        Patient p = repo.getById(id);

        boolean res = super.deletePatient(id);

        if (res && undoManager != null && p != null) {
            undoManager.addAction(new ActionRemove<>(repo, p));
        }
        return res;
    }

    @Override
    public void updateByIDPatient(int id, String name, String email, String telephoneNumber) {
        Patient existing = repo.getById(id);
        Patient oldState = new Patient(existing.getName(), existing.getEmail(), existing.getTelephoneNumber());
        oldState.setID(existing.getID());

        super.updateByIDPatient(id, name, email, telephoneNumber);
        Patient newState = new Patient(name, email, telephoneNumber);
        newState.setID(id);

        if (undoManager != null) {
            undoManager.addAction(new ActionUpdate<>(repo, oldState, newState));
        }
    }
}