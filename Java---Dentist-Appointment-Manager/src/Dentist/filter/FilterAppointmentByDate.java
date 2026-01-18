package filter;

import domain.Appointment;
import domain.AbstractFilter;

public class FilterAppointmentByDate implements AbstractFilter<Appointment> {
    private String date;
    public FilterAppointmentByDate(String date) {
        this.date = date;
    }

    @Override
    public boolean accept(Appointment entity) {
        return entity.getDate().equals(this.date);
    }
}


