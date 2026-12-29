public class Patient extends Person {
    private int age;
    private String diagnosis;

    public Patient(String name, int age, String diagnosis, int patientId) {
        super(patientId, name);
        setAge(age);
        this.diagnosis = diagnosis;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setAge(int age) {
        if (age < 0 || age > 130) {
            throw new IllegalArgumentException("Invalid age: " + age);
        }
        this.age = age;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public String toString() {
        return super.toString() + ", age=" + age + ", diagnosis=" + diagnosis;
    }
}
