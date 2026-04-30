package hadassim.tripmanager;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Teacher implements Person {
    @Id
    String idNumber;
    String firstName;
    String lastName;
    int classNum;

    public Teacher(String firstName, String lastName, String idNumber, int classNum) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNumber = idNumber;
        this.classNum = classNum;
    }

    public Teacher() {}

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getIdNumber() { return idNumber; }
    public int getClassNum() { return classNum; }
    
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
    public void setClassNum(int classNum) { this.classNum = classNum; }
}

    

