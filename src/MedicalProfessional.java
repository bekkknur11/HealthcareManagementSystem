
public class MedicalProfessional {
    private String name;
    private String specialization;
    private int experience;
    private int employeeId;

    // Constructor
    public MedicalProfessional(String name, String specialization,
                               int experience, int employeeId) {
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.employeeId = employeeId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getExperience() {
        return experience;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // Method
    public void displayInfo() {
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Employee ID: " + employeeId);
    }
}
