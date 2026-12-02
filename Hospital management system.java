
import java.util.*;

class Patient {
    int id, age;
    String name, gender, phone, disease;
    String doctor, specialization;

    Patient(int id, String name, int age, String gender,
            String phone, String disease,
            String doctor, String specialization) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.disease = disease;
        this.doctor = doctor;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("\nPatient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Phone: " + phone);
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctor);
        System.out.println("Specialization: " + specialization);
    }
}

class Appointment {
    String patient, doctor, date;

    Appointment(String patient, String doctor, String date) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    void display() {
        System.out.println("\nPatient: " + patient);
        System.out.println("Doctor: " + doctor);
        System.out.println("Date: " + date);
    }
}

public class HospitalManagement {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    static int patientId = 1;

    static void registerPatient() {

        System.out.println("\n--- PATIENT REGISTRATION ---");

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.println("\nSelect Disease:");
        System.out.println("1. Fever");
        System.out.println("2. Heart Problem");
        System.out.println("3. Skin Allergy");
        System.out.println("4. Bone Pain");
        System.out.println("5. Eye Problem");
        System.out.println("6. Dental Problem");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String disease, doctor, specialization;

        switch (choice) {
            case 1:
                disease = "Fever";
                doctor = "Dr. Ravi";
                specialization = "General Physician";
                break;

            case 2:
                disease = "Heart Problem";
                doctor = "Dr. Kumar";
                specialization = "Cardiologist";
                break;

            case 3:
                disease = "Skin Allergy";
                doctor = "Dr. Priya";
                specialization = "Dermatologist";
                break;

            case 4:
                disease = "Bone Pain";
                doctor = "Dr. Anil";
                specialization = "Orthopedic";
                break;

            case 5:
                disease = "Eye Problem";
                doctor = "Dr. Sneha";
                specialization = "Ophthalmologist";
                break;

            case 6:
                disease = "Dental Problem";
                doctor = "Dr. Meena";
                specialization = "Dentist";
                break;

            default:
                System.out.println("Invalid Disease Choice!");
                return;
        }

        Patient p = new Patient(patientId++, name, age,
                gender, phone, disease, doctor, specialization);

        patients.add(p);

        System.out.println("\nPatient Registered Successfully!");
        System.out.println("Patient ID: " + p.id);
        System.out.println("Doctor: " + doctor);
        System.out.println("Specialization: " + specialization);
    }

    static void doctorDetails() {

        System.out.println("\n--- DOCTOR DETAILS ---");

        System.out.println("1. Dr. Ravi - General Physician");
        System.out.println("2. Dr. Kumar - Cardiologist");
        System.out.println("3. Dr. Priya - Dermatologist");
        System.out.println("4. Dr. Anil - Orthopedic");
        System.out.println("5. Dr. Sneha - Ophthalmologist");
        System.out.println("6. Dr. Meena - Dentist");
    }

    static void bookAppointment() {

        System.out.println("\n--- APPOINTMENT BOOKING ---");

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Appointment Date: ");
        String date = sc.nextLine();

        appointments.add(new Appointment(name, doctor, date));

        System.out.println("\nAppointment Booked Successfully!");
    }

    static void viewPatients() {

        System.out.println("\n--- PATIENT RECORDS ---");

        if (patients.isEmpty()) {
            System.out.println("No Patient Records Found!");
            return;
        }

        for (Patient p : patients) {
            p.display();
        }
    }

    static void viewAppointments() {

        System.out.println("\n--- APPOINTMENT RECORDS ---");

        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found!");
            return;
        }

        for (Appointment a : appointments) {
            a.display();
        }
    }

    static void generateBill() {

        System.out.println("\n--- BILLING MANAGEMENT ---");

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Consultation Fee: ");
        double consultation = sc.nextDouble();

        System.out.print("Medicine Charges: ");
        double medicine = sc.nextDouble();

        System.out.print("Other Charges: ");
        double other = sc.nextDouble();
        sc.nextLine();

        if (consultation < 0 || medicine < 0 || other < 0) {
            System.out.println("Invalid Charges!");
            return;
        }

        double total = consultation + medicine + other;

        System.out.println("\n====== HOSPITAL BILL ======");
        System.out.println("Hospital: CITY CARE HOSPITAL");
        System.out.println("Patient Name: " + name);
        System.out.println("Consultation Fee: Rs." + consultation);
        System.out.println("Medicine Charges: Rs." + medicine);
        System.out.println("Other Charges: Rs." + other);
        System.out.println("---------------------------");
        System.out.println("Total Amount: Rs." + total);
        System.out.println("===========================");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       CITY CARE HOSPITAL");
            System.out.println("================================");
            System.out.println("1. Patient Registration");
            System.out.println("2. Doctor Details");
            System.out.println("3. Appointment Booking");
            System.out.println("4. View Patient Records");
            System.out.println("5. Billing Management");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");

            System.out.print("\nEnter Your Choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    doctorDetails();
                    break;

                case 3:
                    bookAppointment();
                    break;

                case 4:
                    viewPatients();
                    break;

                case 5:
                    generateBill();
                    break;

                case 6:
                    viewAppointments();
                    break;

                case 7:
                    System.out.println("Thank You for Visiting!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}


