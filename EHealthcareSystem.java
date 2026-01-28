import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }
}

class Doctor {
    int id;
    String name;
    String specialization;
    double fee;

    Doctor(int id, String name, String specialization, double fee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.fee = fee;
    }
}

class Appointment {
    Patient patient;
    Doctor doctor;

    Appointment(Patient patient, Doctor doctor) {
        this.patient = patient;
        this.doctor = doctor;
    }
}

public class EHealthcareSystem {

    static Scanner sc = new Scanner(System.in);
    static List<Patient> patients = new ArrayList<>();
    static List<Doctor> doctors = new ArrayList<>();
    static List<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {

        // Doctors list
        doctors.add(new Doctor(1, "Dr. Sharma", "Cardiologist", 500));
        doctors.add(new Doctor(2, "Dr. Mehta", "Dermatologist", 400));
        doctors.add(new Doctor(3, "Dr. Khan", "Neurologist", 700));
        doctors.add(new Doctor(4, "Dr. Singh", "General Physician", 300));

        int choice;

        do {
            System.out.println("\n===== E-HEALTHCARE SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. View Doctors");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    viewDoctors();
                    break;
                case 3:
                    bookAppointment();
                    break;
                case 4:
                    viewAppointments();
                    break;
                case 5:
                    generateBill();
                    break;
                case 6:
                    System.out.println("Thank you for using E-Healthcare System 😊");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // Register Patient
    static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        patients.add(new Patient(id, name, age, disease));
        System.out.println("Patient registered successfully!");
    }

    // View Doctors
    static void viewDoctors() {
        System.out.println("\n--- DOCTORS LIST ---");
        for (Doctor d : doctors) {
            System.out.println(d.id + ". " + d.name + " | " + d.specialization + " | Fee: ₹" + d.fee);
        }
    }

    // Book Appointment
    static void bookAppointment() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered!");
            return;
        }

        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();

        Patient selectedPatient = null;
        for (Patient p : patients) {
            if (p.id == pid) {
                selectedPatient = p;
                break;
            }
        }

        if (selectedPatient == null) {
            System.out.println("Patient not found!");
            return;
        }

        viewDoctors();
        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();

        Doctor selectedDoctor = null;
        for (Doctor d : doctors) {
            if (d.id == did) {
                selectedDoctor = d;
                break;
            }
        }

        if (selectedDoctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        appointments.add(new Appointment(selectedPatient, selectedDoctor));
        System.out.println("Appointment booked successfully!");
    }

    // View Appointments
    static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments available!");
            return;
        }

        System.out.println("\n--- APPOINTMENTS ---");
        for (Appointment a : appointments) {
            System.out.println("Patient: " + a.patient.name +
                    " | Doctor: " + a.doctor.name +
                    " | Specialization: " + a.doctor.specialization);
        }
    }

    // Generate Bill
    static void generateBill() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found!");
            return;
        }

        System.out.print("Enter Patient ID for billing: ");
        int pid = sc.nextInt();

        double total = 0;
        boolean found = false;

        for (Appointment a : appointments) {
            if (a.patient.id == pid) {
                System.out.println("Consulted Doctor: " + a.doctor.name +
                        " | Fee: ₹" + a.doctor.fee);
                total += a.doctor.fee;
                found = true;
            }
        }

        if (found) {
            System.out.println("Total Bill Amount: ₹" + total);
        } else {
            System.out.println("No appointments for this patient!");
        }
    }
}
