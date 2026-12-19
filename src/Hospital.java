
public class Hospital {
    private String name;
    private String location;
    private int numberOfBeds;

    // Constructor
    public Hospital(String name, String location, int numberOfBeds) {
        this.name = name;
        this.location = location;
        this.numberOfBeds = numberOfBeds;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    // Method
    public void displayInfo() {
        System.out.println("Hospital: " + name);
        System.out.println("Location: " + location);
        System.out.println("Number of beds: " + numberOfBeds);
    }
}

