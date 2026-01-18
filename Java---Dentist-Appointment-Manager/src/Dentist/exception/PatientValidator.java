package exception;

import domain.Patient;

public class PatientValidator implements IValidator<Patient> {

    @Override
    public void validate(Patient entity) throws ValidationException {
        if (entity.getName() == null || entity.getName().trim().isEmpty()) {
            throw new ValidationException("Name of the patient can't be empty.");
        }

        if (entity.getEmail() == null || !entity.getEmail().contains("@")) {
            throw new ValidationException("Email of the pacient is invalid.");
        }

        if (entity.getTelephoneNumber() == null || entity.getTelephoneNumber().length() < 10) {
            throw new ValidationException("Number of the telephone is invalid.");
        }
    }
}