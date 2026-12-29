public class Doctor extends MedicalProfessional {
    private String specialization;

    public Doctor(String name, String specialization, int experience, int employeeId) {
        super(name, experience, employeeId);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    @Override
    public String toString() {
        return super.toString() + ", specialization=" + specialization;
    }
}
