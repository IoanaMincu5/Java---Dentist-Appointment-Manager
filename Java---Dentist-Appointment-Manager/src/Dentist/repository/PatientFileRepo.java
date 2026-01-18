package repository;

import domain.Patient;

public class PatientFileRepo extends AbstractFileRepo<Patient> {
    public PatientFileRepo(String fileName) {
        super(fileName);
    }

    @Override
    public Patient entityFromString(String line) {
        String[] parts = line.split(",");
        Patient patient = new Patient(parts[1], parts[2], parts[3]);
        patient.setID(Integer.parseInt(parts[0]));
        return patient;
    }

    @Override
    public String entityToString(Patient entity) {
        return entity.getID() + "," + entity.getName() + "," + entity.getEmail() + "," + entity.getTelephoneNumber();
    }
}