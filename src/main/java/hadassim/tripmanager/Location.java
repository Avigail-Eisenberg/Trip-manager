package hadassim.tripmanager;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Location {
    
    @Id
    @Column(name = "id")
    public String ID;
    @Column(name = "coordinates")
    public Coordinates Coordinates;
    @Column(name = "time")
    public LocalDateTime Time;

    public Location() {}

    public Location(String ID, Coordinates Coordinates, LocalDateTime Time) {
        this.ID = ID;
        this.Coordinates = Coordinates;
        this.Time = Time;
    }

    public String getID() {
        return ID;
    }

    public Coordinates getCoordinates() {
        return Coordinates;
    }

    public LocalDateTime getTime() {
        return Time;
    }
}
