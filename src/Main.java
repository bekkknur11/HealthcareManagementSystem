import java.util.List;

public class Main {

    public static void main(String[] args) {
        Hospital hospital = new Hospital("City Hospital", "Astana", 500);

        hospital.addPerson(new Patient("Alex", 20, "Flu", 101));
        hospital.addPerson(new Patient("John", 35, "Pneumonia", 102));
        hospital.addPerson(new Patient("Aruzhan", 8, "Flu", 103));
        hospital.addPerson(new Doctor("Dr. Smith", "Cardiology", 15, 201));
        hospital.addPerson(new Doctor("Dr. Brown", "Neurology", 10, 202));
        hospital.addPerson(new Nurse("Dana", "Emergency", 4, 301));

        System.out.println(hospital);

        // Polymorphism: same call, different toString() for each class
        print("ALL PEOPLE", hospital.getPeople());
        print("SEARCH: 'dr'", hospital.searchByName("dr"));
        print("PATIENTS AGED 18+", hospital.filterPatientsByMinAge(18));
        print("STAFF WITH 10+ YEARS", hospital.filterStaffByMinExperience(10));
        print("SORTED BY NAME", hospital.sortByName());
        print("PATIENTS BY AGE", hospital.sortPatientsByAge());
        print("STAFF BY EXPERIENCE", hospital.sortStaffByExperience());

        // equals() and hashCode()
        Patient first = new Patient("Alex", 20, "Flu", 101);
        Patient copy = new Patient("Alex", 20, "Flu", 101);
        System.out.println("\n===== EQUALITY =====");
        System.out.println("first == copy: " + (first == copy));
        System.out.println("first.equals(copy): " + first.equals(copy));
        System.out.println("Same hashCode: " + (first.hashCode() == copy.hashCode()));
        System.out.println("Duplicate added: " + hospital.addPerson(copy));
    }

    private static void print(String title, List<? extends Person> list) {
        System.out.println("\n===== " + title + " =====");
        for (Person p : list) {
            System.out.println(p);
        }
    }
}
