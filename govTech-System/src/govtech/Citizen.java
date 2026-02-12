package govtech;

import java.io.Serializable;

public class Citizen implements Serializable {
    private static final long serialVersionUID = 1L;
    private String citizenId; // e.g., National ID
    private String name;
    private String email;

    public Citizen(String citizenId, String name, String email) {
        this.citizenId = citizenId;
        this.name = name;
        this.email = email;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Citizen{" +
                "ID='" + citizenId + '\'' +
                ", Name='" + name + '\'' +
                ", Email='" + email + '\'' +
                '}';
    }
}
