package hadassim.tripmanager;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class Coordinates {
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "Degrees", column = @Column(name = "longitude_degrees")),
        @AttributeOverride(name = "Minutes", column = @Column(name = "longitude_minutes")),
        @AttributeOverride(name = "Seconds", column = @Column(name = "longitude_seconds"))
    })
    public DMS Longitude;
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "Degrees", column = @Column(name = "latitude_degrees")),
        @AttributeOverride(name = "Minutes", column = @Column(name = "latitude_minutes")),
        @AttributeOverride(name = "Seconds", column = @Column(name = "latitude_seconds"))
    })
    public DMS Latitude;

    public Coordinates() {}

    public Coordinates(DMS Longitude, DMS Latitude) {
        this.Longitude = Longitude;
        this.Latitude = Latitude;
    }

    public DMS getLongitude() {
        return Longitude;
    }

    public DMS getLatitude() {
        return Latitude;
    }


    public void setLongitude(DMS longitude) {
        this.Longitude = longitude;
    }

    public void setLatitude(DMS latitude) {
        this.Latitude = latitude;
    }
}   

