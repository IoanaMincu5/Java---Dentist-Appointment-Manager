package domain;

import java.util.Objects;
import java.io.Serializable;

public class Appointment implements IdentifiableEntity<Integer>, Serializable {
    private Integer id;
    private int patientId;
    public String date;
    public String time;

    public Appointment(int id, int patientId, String date, String time) {
        this.id = id;
        this.patientId = patientId;
        this.date = date;
        this.time = time;
    }

    public Appointment() {
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getDate(){
        return date;
    }

    public String getTime(){
        return time;
    }

    public int getPatientId(){
        return patientId;
    }

    @Override
    public String toString() {
        return "Appointment [id=" + id + ", patientId=" + patientId + ", date=" + date + ", time=" + time + "]";
    }



    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other != null && other.getClass() != this.getClass()) return false;
        Appointment a = (Appointment) other;
//        if(this.name.equals(a.name) && this.specialty.equals(a.specialty) && this.location.equals(a.location) && this.grade == a.grade) return true;

//        return false;

        return this.id == a.id;
    }

    @Override
    public int hashCode() {
        //return Objects.hash(this.name, this.specialty, this.location, this.grade);
        return Objects.hash(this.id);
    }

    @Override
    public Integer getID() {
        return  this.id;
    }

    @Override
    public void setID(Integer id) {
        this.id = id;
    }

}