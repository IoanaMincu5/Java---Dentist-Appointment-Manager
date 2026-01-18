package filter;

import domain.Patient;
import domain.AbstractFilter;

public class FilterPatientByEmail implements AbstractFilter<Patient> {
    private String email;

    public FilterPatientByEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean accept(Patient entity) {
        return entity.getEmail().equals(this.email);
    }
}