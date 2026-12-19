
public class Patient {
    private String name;
    private int age;
    private String diagnosis;
    private int patientId;

    // Constructor
    public Patient(String name, int age, String diagnosis, int patientId) {
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
        this.patientId = patientId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public int getPatientId() {
        return patientId;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    // Method
    public void displayInfo() {
        System.out.println("Patient: " + name);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Patient ID: " + patientId);
    }
}
