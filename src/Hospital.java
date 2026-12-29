import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Hospital {
    private final String name;
    private final String location;
    private int numberOfBeds;

    // Data pool: one list for patients, staff, or any other Person
    private final List<Person> people = new ArrayList<>();

    public Hospital(String name, String location, int numberOfBeds) {
        this.name = name;
        this.location = location;
        setNumberOfBeds(numberOfBeds);
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        if (numberOfBeds < 0) {
            throw new IllegalArgumentException("Beds cannot be negative");
        }
        this.numberOfBeds = numberOfBeds;
    }

    // Returns a copy, so outside code cannot change our list
    public List<Person> getPeople() {
        return new ArrayList<>(people);
    }

    // Returns false for duplicates (contains() uses equals())
    public boolean addPerson(Person person) {
        if (people.contains(person)) {
            return false;
        }
        people.add(person);
        return true;
    }

    // ----- Searching -----
    public List<Person> searchByName(String text) {
        List<Person> result = new ArrayList<>();
        for (Person p : people) {
            if (p.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // ----- Filtering -----
    public List<Patient> getPatients() {
        List<Patient> result = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof Patient) {
                result.add((Patient) p);
            }
        }
        return result;
    }

    public List<MedicalProfessional> getStaff() {
        List<MedicalProfessional> result = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof MedicalProfessional) {
                result.add((MedicalProfessional) p);
            }
        }
        return result;
    }

    public List<Patient> filterPatientsByMinAge(int minAge) {
        List<Patient> result = getPatients();
        result.removeIf(p -> p.getAge() < minAge);
        return result;
    }

    public List<MedicalProfessional> filterStaffByMinExperience(int minYears) {
        List<MedicalProfessional> result = getStaff();
        result.removeIf(s -> s.getExperience() < minYears);
        return result;
    }

    // ----- Sorting -----
    public List<Person> sortByName() {
        List<Person> result = getPeople();
        result.sort(Comparator.comparing(Person::getName));
        return result;
    }

    public List<Patient> sortPatientsByAge() {
        List<Patient> result = getPatients();
        result.sort(Comparator.comparingInt(Patient::getAge));
        return result;
    }

    public List<MedicalProfessional> sortStaffByExperience() {
        List<MedicalProfessional> result = getStaff();
        result.sort(Comparator.comparingInt(MedicalProfessional::getExperience).reversed());
        return result;
    }

    @Override
    public String toString() {
        return "Hospital [name=" + name + ", location=" + location + ", beds=" + numberOfBeds + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hospital)) return false;
        Hospital other = (Hospital) o;
        return Objects.equals(name, other.name) && Objects.equals(location, other.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, location);
    }
}
