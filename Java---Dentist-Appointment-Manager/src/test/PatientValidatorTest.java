import exception.PatientValidator;
import exception.ValidationException;
import domain.Patient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PatientValidatorTest {

    private PatientValidator validator;

    @BeforeEach
    void setUp() {
        validator = new PatientValidator();
    }

    @Test
    void testValidate_ValidPatient_NoExceptionThrown() {
        Patient validPatient = new Patient("John Doe", "john.doe@email.com", "1234567890");

        assertDoesNotThrow(() -> {
            validator.validate(validPatient);
        });
    }

    @Test
    void testValidate_NullName_ThrowsValidationException() {
        Patient patient = new Patient(null, "john.doe@email.com", "1234567890");

        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validate(patient);
        });

        assertEquals("Name of the patient can't be empty.", ex.getMessage());
    }

    @Test
    void testValidate_EmptyName_ThrowsValidationException() {
        Patient patient = new Patient("   ", "john.doe@email.com", "1234567890");

        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validate(patient);
        });

        assertEquals("Name of the patient can't be empty.", ex.getMessage());
    }

    @Test
    void testValidate_InvalidEmail_ThrowsValidationException() {
        Patient patient = new Patient("John Doe", "john.doe.email.com", "1234567890");

        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validate(patient);
        });

        assertEquals("Email of the pacient is invalid.", ex.getMessage());
    }

    @Test
    void testValidate_NullEmail_ThrowsValidationException() {
        Patient patient = new Patient("John Doe", null, "1234567890");

        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validate(patient);
        });

        assertEquals("Email of the pacient is invalid.", ex.getMessage());
    }

    @Test
    void testValidate_TelephoneTooShort_ThrowsValidationException() {
        Patient patient = new Patient("John Doe", "john.doe@email.com", "12345");

        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validate(patient);
        });

        assertEquals("Number of the telephone is invalid.", ex.getMessage());
    }

    @Test
    void testValidate_TelephoneNull_ThrowsValidationException() {
        Patient patient = new Patient("John Doe", "john.doe@email.com", null);

        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validate(patient);
        });

        assertEquals("Number of the telephone is invalid.", ex.getMessage());
    }
}