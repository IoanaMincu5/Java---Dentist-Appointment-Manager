package repository;

import domain.Appointment;
import exception.ServiceException;

import java.sql.*;

public class AppointmentDBRepo extends Repository<Appointment> {
    private final String url;

    public AppointmentDBRepo(String url) {
        this.url = "jdbc:sqlite:"+url;
        createTable();
        loadFromDB();
    }

    private void createTable() {
        try(Connection connection=DriverManager.getConnection(url);
        Statement statement=connection.createStatement()){
            statement.execute("CREATE TABLE IF NOT EXISTS appointments("+
                    "id INTEGER PRIMARY KEY, "+
                    "patient_id INTEGER, "+
                    "date TEXT, "+
                    "time TEXT)");
        } catch (SQLException e) {
            throw new ServiceException("Error creating DB table", e);
        }
    }

    private void loadFromDB() {
        try(Connection connection=DriverManager.getConnection(url);
            PreparedStatement statement=connection.prepareStatement("SELECT * FROM appointments")){
            ResultSet resultSet=statement.executeQuery();
            while(resultSet.next()){
                Integer id=resultSet.getInt("id");
                int patientId=resultSet.getInt("patient_id");
                String date=resultSet.getString("date");
                String time=resultSet.getString("time");
                Appointment appointment=new Appointment(id,patientId,date,time);
                appointment.setID(id);
                super.elements.put(id,appointment);
            }
            int maxID=-1;
            for(Integer id:super.elements.keySet()){
                if(id>maxID) maxID=id;
            }
            super.id=maxID+1;
        } catch (SQLException e) {
            throw new ServiceException("Error loading DB table", e);
        }
    }

    @Override
    public Appointment add(Appointment entity) {
        entity.setID(super.id);
        try (Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement=connection.prepareStatement("INSERT INTO appointments VALUES (?,?,?,?)")){
            statement.setInt(1,entity.getID());
            statement.setInt(2,entity.getPatientId());
            statement.setString(3, entity.getDate());
            statement.setString(4, entity.getTime());
            statement.executeUpdate();
            return entity;
        } catch (SQLException e){
            throw new ServiceException("Error saving to DB", e);
        }
    }

    @Override
    public boolean delete(int id) {
        super.delete(id);
        try(Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement= connection.prepareStatement("DELETE FROM appointments WHERE id=?")){
            statement.setInt(1,id);
            statement.executeUpdate();
            return true;
        } catch (SQLException e){
            throw new ServiceException("Error saving to DB", e);
        }
    }

    @Override
    public void update(Appointment entity) {
        super.update(entity);
        try(Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement= connection.prepareStatement("UPDATE appointments SET patient_id=?, date=?, time=? WHERE id=?")){
            statement.setInt(1,entity.getPatientId());
            statement.setString(2, entity.getDate());
            statement.setString(3, entity.getTime());
            statement.setInt(4,entity.getID());
            statement.executeUpdate();
        } catch (SQLException e){
            throw new ServiceException("Error updating DB", e);
        }
    }

}
