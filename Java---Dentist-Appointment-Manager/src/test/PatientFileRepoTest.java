import domain.Patient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import repository.PatientFileRepo;

import java.io.File;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PatientFileRepoTest {

    private PatientFileRepo patientFileRepo;

    @BeforeEach
    void setUp(@TempDir Path tempDir) {
        File testFile = tempDir.resolve("test-patients.txt").toFile();
        patientFileRepo = new PatientFileRepo(testFile.getAbsolutePath());
    }

    @Test
    void testEntityFromString() {
        String line = "1,John Doe,john@email.com,1234567890";
        Patient patient = patientFileRepo.entityFromString(line);
        assertNotNull(patient);
        assertEquals(1, patient.getID());
        assertEquals("John Doe", patient.getName());
        assertEquals("john@email.com", patient.getEmail());
        assertEquals("1234567890", patient.getTelephoneNumber());
    }

    @Test
    void testEntityToString() {
        Patient patient = new Patient("Jane Doe", "jane@email.com", "0987654321");
        patient.setID(2);
        String expectedLine = "2,Jane Doe,jane@email.com,0987654321";
        String actualLine = patientFileRepo.entityToString(patient);
        assertEquals(expectedLine, actualLine);
    }
}