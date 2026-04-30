package hadassim.tripmanager;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Embeddable; 

@Embeddable
public class DMS {
    public String Degrees;
    public String Minutes;
    public String Seconds;

    public DMS(@JsonProperty("Degrees") String degrees, 
    @JsonProperty("Minutes") String minutes, 
    @JsonProperty("Seconds") String seconds) {
        this.Degrees = degrees;
        this.Minutes = minutes;
        this.Seconds = seconds;
    }

    public DMS() {}

    public double toDecimal() {
        try {
            double d = Double.parseDouble(this.Degrees);
            double m = Double.parseDouble(this.Minutes);
            double s = Double.parseDouble(this.Seconds);
            return d + (m / 60.0) + (s / 3600.0);
        } catch (Exception e) {
            return 0;
        }
    }

    public int getDegrees() {
        return Integer.parseInt(Degrees);
    }

    public int getMinutes() {
        return Integer.parseInt(Minutes);
    }

    public int getSeconds() {
        return Integer.parseInt(Seconds);
    }

    public void setDegrees(String degrees) {
    this.Degrees = degrees;
}
public void setMinutes(String minutes) {
    this.Minutes = minutes;
}
public void setSeconds(String seconds) {
    this.Seconds = seconds;
}
}