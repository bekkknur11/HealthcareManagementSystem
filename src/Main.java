
public class Main {

    public static void main(String[] args) {

        // Creating Patient objects
        Patient patient1 = new Patient(
                "Alex", 20, "Flu", 101);

        Patient patient2 = new Patient(
                "John", 35, "Pneumonia", 102);

        // Creating MedicalProfessional objects
        MedicalProfessional doctor1 = new MedicalProfessional(
                "Dr. Smith", "Cardiology", 15, 201);

        MedicalProfessional doctor2 = new MedicalProfessional(
                "Dr. Brown", "Neurology", 10, 202);

        // Creating Hospital objects
        Hospital hospital1 = new Hospital(
                "City Hospital", "Astana", 500);

        Hospital hospital2 = new Hospital(
                "Central Hospital", "Almaty", 300);

        // Displaying patients
        System.out.println("===== PATIENTS =====");
        patient1.displayInfo();
        System.out.println();
        patient2.displayInfo();

        // Displaying doctors
        System.out.println("\n===== MEDICAL PROFESSIONALS =====");
        doctor1.displayInfo();
        System.out.println();
        doctor2.displayInfo();

        // Displaying hospitals
        System.out.println("\n===== HOSPITALS =====");
        hospital1.displayInfo();
        System.out.println();
        hospital2.displayInfo();

        // Comparing patients by age
        System.out.println("\n===== COMPARISONS =====");

        if (patient1.getAge() > patient2.getAge()) {
            System.out.println(patient1.getName() + " is older.");
        } else if (patient1.getAge() < patient2.getAge()) {
            System.out.println(patient2.getName() + " is older.");
        } else {
            System.out.println("Both patients are the same age.");
        }

        // Comparing doctors by experience
        if (doctor1.getExperience() > doctor2.getExperience()) {
            System.out.println(doctor1.getName()
                    + " has more experience.");
        } else {
            System.out.println(doctor2.getName()
                    + " has more experience.");
        }

        // Comparing hospitals by number of beds
        if (hospital1.getNumberOfBeds()
                > hospital2.getNumberOfBeds()) {
            System.out.println(hospital1.getName()
                    + " is larger by bed capacity.");
        } else {
            System.out.println(hospital2.getName()
                    + " is larger by bed capacity.");
        }
    }
}
