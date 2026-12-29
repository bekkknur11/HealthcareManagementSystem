public class Nurse extends MedicalProfessional {
    private String department;

    public Nurse(String name, String department, int experience, int employeeId) {
        super(name, experience, employeeId);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole() {
        return "Nurse";
    }

    @Override
    public String toString() {
        return super.toString() + ", department=" + department;
    }
}
