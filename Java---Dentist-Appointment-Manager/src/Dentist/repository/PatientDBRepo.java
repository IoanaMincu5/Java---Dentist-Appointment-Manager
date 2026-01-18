package repository;

import domain.Patient;
import exception.ServiceException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class PatientDBRepo extends Repository<Patient> {
    private final String url;

    public PatientDBRepo(String url) {
        this.url = "jdbc:sqlite:" + url;
        createTable();
        loadFromDB();
    }

    private void createTable() {
        try(Connection connection=DriverManager.getConnection(url);
            Statement statement=connection.createStatement()){
            statement.execute("Create table if not exists patients("+
                    "id INTEGER PRIMARY KEY, "+
                    "name TEXT, "+
                    "email TEXT, "+
                    "phone TEXT)");
        } catch(SQLException e){
            throw new ServiceException("Error creating DB table", e);
        }
    }

    private void loadFromDB() {
        try(Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement=connection.prepareStatement("SELECT * FROM patients")) {
            ResultSet resutlSet = statement.executeQuery();
            while (resutlSet.next()) {
                Integer id = resutlSet.getInt("id");
                String name = resutlSet.getString("name");
                String email = resutlSet.getString("email");
                String phone = resutlSet.getString("phone");
                Patient patient = new Patient(name, email, phone);
                patient.setID(id);
                super.elements.put(id, patient);
            }
            int maxID = -1;
            for (Integer id : super.elements.keySet()) {
                if (id > maxID)
                    maxID = id;
            }
            super.id = maxID + 1;
        } catch (Exception e) {
            throw new ServiceException("Error loading DB", e);
        }
    }

    @Override
    public Patient add(Patient entity) {
        entity.setID(super.id);
        super.add(entity);

        try(Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement=connection.prepareStatement("INSERT INTO patients VALUES (?,?,?,?)")){
            statement.setInt(1, entity.getID());
            statement.setString(2, entity.getName());
            statement.setString(3, entity.getEmail());
            statement.setString(4,entity.getTelephoneNumber());
            statement.executeUpdate();
            return entity;
        } catch(SQLException e){
            throw new ServiceException("Error saving to DB", e);
        }
    }

    @Override
    public boolean delete(int id) {
        super.delete(id);
        try(Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement=connection.prepareStatement("DELETE FROM patients WHERE id=?")){
            statement.setInt(1,id);
            statement.executeUpdate();
            return true;
        } catch(SQLException e){
            throw new ServiceException("Error deleting from DB", e);
        }
    }

    @Override
    public void update(Patient entity) {
        super.update(entity);
        try(Connection connection=DriverManager.getConnection(url);
        PreparedStatement statement=connection.prepareStatement("UPDATE patients SET name=?, email=?, phone=? WHERE id=?")){
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getEmail());
            statement.setString(3, entity.getTelephoneNumber());
            statement.setInt(4,entity.getID());
            statement.executeUpdate();
        } catch(SQLException e){
            throw new ServiceException("Error updating DB", e);
        }
    }
}
