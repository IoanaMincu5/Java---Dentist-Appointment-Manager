import domain.Patient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PatientTest {

    private Patient patient;

    @BeforeEach
    void setUp() {
        patient = new Patient("John Doe", "john@email.com", "123456");
        patient.setID(1);
    }

    @Test
    void testConstructorAndGetters() {
        Patient newPatient = new Patient("Jane Doe", "jane@email.com", "654321");

        assertNotNull(newPatient);
        assertEquals("Jane Doe", newPatient.getName());
        assertEquals("jane@email.com", newPatient.getEmail());
        assertEquals("654321", newPatient.getTelephoneNumber());
        assertNull(newPatient.getID(), "ID should be null after construction");
    }

    @Test
    void testSetters() {
        patient.setName("John A. Doe");
        assertEquals("John A. Doe", patient.getName());

        patient.setEmail("john.a.doe@email.com");
        assertEquals("john.a.doe@email.com", patient.getEmail());

        patient.setTelephoneNumber("987654");
        assertEquals("987654", patient.getTelephoneNumber());

        patient.setID(99);
        assertEquals(99, patient.getID());
    }

    @Test
    void testToString() {
        String patientString = patient.toString();

        assertTrue(patientString.contains("id=1"));
        assertTrue(patientString.contains("name=John Doe"));
        assertTrue(patientString.contains("email=john@email.com"));
        assertTrue(patientString.contains("telephoneNumber=123456"));
    }

    @Test
    void testEquals_SameObject() {
        assertTrue(patient.equals(patient), "A patient must be equal to itself.");
    }

    @Test
    void testEquals_NullObject() {
        assertFalse(patient.equals(null), "A patient cannot be equal to null.");
    }

    @Test
    void testEquals_DifferentClass() {
        assertFalse(patient.equals(new Object()), "A patient cannot be equal to an object of a different class.");
    }

    @Test
    void testEquals_DifferentId() {
        Patient differentPatient = new Patient("John Doe", "john@email.com", "123456");
        differentPatient.setID(2);

        assertFalse(patient.equals(differentPatient), "Patients with different IDs should not be equal.");
    }

    @Test
    void testEquals_SameId() {
        Patient samePatient = new Patient("Jane Smith", "jane@email.com", "999999");
        samePatient.setID(1);

        assertTrue(patient.equals(samePatient), "Patients with the same ID should be equal.");
    }


    @Test
    void testHashCode_SameId() {
        Patient samePatient = new Patient("Jane Smith", "jane@email.com", "999999");
        samePatient.setID(1);

        assertEquals(patient.hashCode(), samePatient.hashCode(), "Patients with the same ID must have the same hashCode.");
    }

    @Test
    void testHashCode_DifferentId() {
        Patient differentPatient = new Patient("John Doe", "john@email.com", "123456");
        differentPatient.setID(2);

        assertNotEquals(patient.hashCode(), differentPatient.hashCode(), "Patients with different IDs should ideally have different hashCodes.");
    }
}