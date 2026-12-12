
public class TestValidation {
    public static void main(String[] args) {

        HospitalManagement hospital = new HospitalManagement();

        System.out.println("=== Invalid Patient Search ===");
        hospital.searchPatient(9999);

        System.out.println("\n=== Invalid Patient Update ===");
        hospital.updatePatient(9999, "Test", 25, "Fever");

        System.out.println("\n=== Invalid Patient Deletion ===");
        hospital.deletePatient(9999);
    }
}
