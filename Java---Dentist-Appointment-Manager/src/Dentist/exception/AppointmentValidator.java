package exception;

import domain.Appointment;
import java.util.regex.Pattern;

public class AppointmentValidator implements IValidator<Appointment> {

    private static final Pattern date = Pattern.compile("^\\d{2}.\\d{2}.\\d{4}$");
    private static final Pattern time = Pattern.compile("^\\d{2}:\\d{2}$");

    @Override
    public void validate(Appointment entity) throws ValidationException {

        if (entity.getPatientId() < 0) {
            throw new ValidationException("Patient ID cannot be negative.");
        }

        if (entity.getDate() == null || entity.getDate().trim().isEmpty()) {
            throw new ValidationException("Appointment date cannot be empty.");
        }
        if (!date.matcher(entity.getDate()).matches()) {
            throw new ValidationException("Invalid date format. Please use DD-MM-YYYY.");
        }

        if (entity.getTime() == null || entity.getTime().trim().isEmpty()) {
            throw new ValidationException("Appointment time cannot be empty.");
        }
        if (!time.matcher(entity.getTime()).matches()) {
            throw new ValidationException("Invalid time format. Please use HH:MM.");
        }
    }
}