import java.util.Objects;

public abstract class MedicalProfessional extends Person {
    private int experience;

    public MedicalProfessional(String name, int experience, int employeeId) {
        super(employeeId, name);
        setExperience(experience);
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        this.experience = experience;
    }

    @Override
    public String toString() {
        return super.toString() + ", experience=" + experience + " years";
    }

    // Employee IDs are unique across all staff, so a Doctor and a Nurse
    // with the same ID count as the same employee
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MedicalProfessional)) return false;
        return getId() == ((MedicalProfessional) o).getId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
