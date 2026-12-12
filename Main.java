
public class Main {
    public static void main(String[] args) {

        HospitalManagement hospital = new HospitalManagement();

        System.out.println("===== HOSPITAL PATIENT MANAGEMENT SYSTEM =====");

        System.out.println("\n--- Patient Registration ---");

        hospital.addPatient("Arun", 35, "Fever");
        hospital.addPatient("Priya", 28, "Migraine");
        hospital.addPatient("Kumar", 45, "Diabetes");

        System.out.println("\n--- All Patient Records ---");

        hospital.viewPatients();

        System.out.println("\n--- Search Patient ---");

        hospital.searchPatient(1002);

        System.out.println("\n--- Update Patient ---");

        hospital.updatePatient(1002, "Priya", 28, "Headache");

        hospital.searchPatient(1002);

        System.out.println("\n--- Delete Patient ---");

        hospital.deletePatient(1003);

        System.out.println("\n--- Final Patient Records ---");

        hospital.viewPatients();
    }
}
