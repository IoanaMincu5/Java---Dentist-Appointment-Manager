package domain;
import java.util.Objects;
import java.io.Serializable;

public class Patient implements IdentifiableEntity<Integer>, Serializable {
    private Integer id;
    private String name;
    private String email;
    private String telephoneNumber;

    public Patient(String name, String email, String telephoneNumber) {
        this.name = name;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
    }

    public Patient() {
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    @Override
    public String toString() {
        return "Patient [id=" + id + ", name=" + name + ", email=" + email + ", telephoneNumber=" + telephoneNumber + "]";
    }


    @Override
    public Integer getID() {
        return id;
    }

    @Override
    public void setID(Integer id) {
        this.id = (Integer) id;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || other.getClass() != this.getClass()) return false;
        Patient p = (Patient) other;
//        if(this.name.equals(p.name) && this.specialty.equals(p.specialty) && this.location.equals(p.location) && this.grade == p.grade) return true;

//        return false;

        return Objects.equals(this.id, p.id);
    }

    @Override
    public int hashCode() {
        //return Objects.hash(this.name, this.specialty, this.location, this.grade);
        return Objects.hash(this.id);
    }
}