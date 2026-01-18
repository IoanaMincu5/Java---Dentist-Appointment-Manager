package repository;
import domain.Appointment;

public class AppointmentFileRepo extends AbstractFileRepo<Appointment> {
    public AppointmentFileRepo(String fileName) {
        super(fileName);
    }

    @Override
    protected Appointment entityFromString(String line) {
        String[] parts = line.split(",");
        Appointment appointment = new Appointment(0, Integer.parseInt(parts[1]), parts[2], parts[3]);
        appointment.setID(Integer.parseInt(parts[0]));
        return appointment;
    }

    @Override
    protected String entityToString(Appointment entity) {
        return entity.getID() + "," + entity.getPatientId() + "," + entity.getDate() + "," + entity.getTime();
    }
}