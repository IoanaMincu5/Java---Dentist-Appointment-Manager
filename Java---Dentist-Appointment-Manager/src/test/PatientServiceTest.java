import domain.Appointment;
import domain.Patient;
import exception.PatientValidator;
import exception.ValidationException;
import repository.IRepository;
import repository.Repository;
import service.PatientService;
import exception.ServiceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class PatientServiceTest {

    private PatientService patientService;
    private IRepository<Patient, Integer> testRepo;
    private IRepository<Appointment, Integer> testAppointmentsRepo;
    private PatientValidator testValidator;

    @BeforeEach
    void setUp() {
        testRepo = new Repository<>();
        testValidator = new PatientValidator();
        IRepository<domain.Appointment, Integer> testAppointmentRepo = new Repository<>();
        patientService = new PatientService(testRepo, testValidator, testAppointmentRepo);
    }

    @Test
    void testAddPatient_ValidData_AddsPatient() {
        patientService.addPatient("John Doe", "john@email.com", "1234567890");

        assertEquals(1, patientService.getSize());
        assertEquals("John Doe", patientService.getPatientByID(0).getName());
    }

    @Test
    void testAddPatient_InvalidData_ThrowsValidationException() {
        assertThrows(ValidationException.class, () -> {
            patientService.addPatient("", "john@email.com", "1234567890");
        });
        assertEquals(0, patientService.getSize());
    }

    @Test
    void testDeletePatient_ExistingId_DeletesPatient() {
        patientService.addPatient("John Doe", "john@email.com", "1234567890");
        assertEquals(1, patientService.getSize());

        patientService.deletePatient(0);

        assertEquals(0, patientService.getSize());
    }

    @Test
    void testDeletePatient_NonExistingId_ThrowsException() {
        assertThrows(ServiceException.class, () -> {
            patientService.deletePatient(99);
        });
    }

    @Test
    void testUpdateByIDPatient_ValidData_UpdatesPatient() {
        patientService.addPatient("John Doe", "john@email.com", "1234567890");

        patientService.updateByIDPatient(0, "Jane Doe", "jane@email.com", "0987654321");

        Patient updatedPatient = patientService.getPatientByID(0);
        assertEquals("Jane Doe", updatedPatient.getName());
        assertEquals("jane@email.com", updatedPatient.getEmail());
    }

    @Test
    void testUpdateByIDPatient_InvalidData_ThrowsValidationException() {
        patientService.addPatient("John Doe", "john@email.com", "1234567890");

        assertThrows(ValidationException.class, () -> {
            patientService.updateByIDPatient(0, "Jane Doe", "invalid-email", "0987654321");
        });

        Patient originalPatient = patientService.getPatientByID(0);
        assertEquals("Jane Doe", originalPatient.getName());
    }

    @Test
    void testFilterPatientByName_ReturnsCorrectly() {
        patientService.addPatient("Ana Popescu", "ana@email.com", "1234567890");
        patientService.addPatient("Andrei Pop", "andrei@email.com", "1234567891");
        patientService.addPatient("Mihai Ion", "mihai@email.com", "1234567892");

        ArrayList<Patient> results = patientService.filterPatientByName("pop");

        assertEquals(2, results.size());
        assertTrue(results.stream().anyMatch(p -> p.getName().equals("Ana Popescu")));
        assertTrue(results.stream().anyMatch(p -> p.getName().equals("Andrei Pop")));
    }

    @Test
    void testFilterPatientByEmail_ReturnsCorrectly() {
        patientService.addPatient("Ana Popescu", "ana@email.com", "1234567890");
        patientService.addPatient("Andrei Pop", "andrei@email.com", "1234567891");

        ArrayList<Patient> results = patientService.filterPatientByEmail("ana@email.com");

        assertEquals(1, results.size());
        assertEquals("Ana Popescu", results.get(0).getName());
    }

    @Test
    void testGetAll_WhenRepositoryIsEmpty_ShouldReturnEmptyList() {
        ArrayList<Patient> allPatients = patientService.getAll();

        assertNotNull(allPatients);
        assertTrue(allPatients.isEmpty(), "The list should be empty when no patients have been added.");
    }

    @Test
    void testGetAll_WhenRepositoryHasData_ShouldReturnAllPatients() {
        patientService.addPatient("John Doe", "john@email.com", "1234567890");
        patientService.addPatient("Jane Smith", "jane@email.com", "0987654321");

        ArrayList<Patient> allPatients = patientService.getAll();

        assertNotNull(allPatients);
        assertEquals(2, allPatients.size(), "The list should contain two patients.");

        assertTrue(allPatients.stream().anyMatch(patient -> patient.getName().equals("John Doe")));

        assertTrue(allPatients.stream().anyMatch(patient -> patient.getName().equals("Jane Smith")));
    }
}