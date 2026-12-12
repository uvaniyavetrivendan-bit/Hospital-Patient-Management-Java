
import java.util.ArrayList;
import java.io.*;

public class HospitalManagement {

    private ArrayList<Patient> patients = new ArrayList<>();
    private int nextId = 1001;
    private final String FILE_NAME = "patients.csv";

    public HospitalManagement() {
        loadPatients();
    }

    // Register patient
    public void addPatient(String name, int age, String disease) {
        Patient patient = new Patient(nextId++, name, age, disease);
        patients.add(patient);
        savePatients();

        System.out.println("Patient registered successfully!");
        patient.display();
    }

    // View all patients
    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient patient : patients) {
            patient.display();
            System.out.println("--------------------");
        }
    }

    // Search patient
    public void searchPatient(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                patient.display();
                return;
            }
        }

        System.out.println("Patient not found.");
    }

    // Update patient
    public void updatePatient(int id, String name, int age, String disease) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == id) {
                patients.set(i, new Patient(id, name, age, disease));
                savePatients();

                System.out.println("Patient updated successfully!");
                return;
            }
        }

        System.out.println("Patient not found.");
    }

    // Delete patient
    public void deletePatient(int id) {
        boolean removed = patients.removeIf(p -> p.getId() == id);

        if (removed) {
            savePatients();
            System.out.println("Patient deleted successfully!");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Save patient records
    private void savePatients() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Patient patient : patients) {
                writer.println(patient.toCSV());
            }

            System.out.println("Records saved to file.");

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    // Load existing patient records
    private void loadPatients() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    continue;
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String disease = data[3];

                patients.add(new Patient(id, name, age, disease));
                nextId = Math.max(nextId, id + 1);
            }

            System.out.println("Existing patient records loaded.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}
