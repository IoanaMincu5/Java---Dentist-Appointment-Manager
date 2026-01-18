package filter;

import domain.Appointment;
import domain.AbstractFilter;

public class FilterAppointmentByTime implements AbstractFilter<Appointment> {
    private String time;

    public FilterAppointmentByTime(String time) {
        this.time = time;
    }

    @Override
    public boolean accept(Appointment entity) {
        return entity.getTime().equals(this.time);
    }
}