package hospital;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final int INVALID_NUMBER = -1;

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        // Patients: two with the parameterized constructor, one with the no-argument constructor.
        Patient aruzhan = new Patient("Aruzhan Seitkali", 29, "Migraine", 5000);
        Patient daniyar = new Patient("Daniyar Omarov", 54, "Hypertension", 12500.50);
        Patient elena = new Patient();
        elena.setName("Elena Voronova");
        elena.setAge(8);
        elena.setDiagnosis("Bronchitis");

        // Doctors: the third one has no specialization yet.
        Doctor nurlan = new Doctor("Nurlan Akhmetov", 47, "Cardiology", 850000);
        Doctor saule = new Doctor("Saule Bekova", 39, "Neurology", 780000);
        Doctor timur = new Doctor();
        timur.setName("Timur Kassymov");
        timur.setAge(34);
        timur.setSalary(640000);

        Patient[] patients = {aruzhan, daniyar, elena};
        Doctor[] doctors = {nurlan, saule, timur};

        Department[] departments = {
                new Department("Heart and Brain Center", new Doctor[]{nurlan, saule}),
                new Department("Children's Department", new Doctor[]{timur})
        };

        Appointment[] appointments = {
                new Appointment(aruzhan, saule, "2027-01-18", "09:30", "Room 204"),
                new Appointment(daniyar, nurlan, "2027-01-18", "11:00", "Room 310"),
                new Appointment(elena, timur, "2027-01-19", "14:15", "Room 112")
        };

        // One Person array holds both subclasses.
        Person[] people = {aruzhan, daniyar, elena, nurlan, saule, timur};

        demonstratePolymorphism(people);
        demonstrateSuperclasses(timur);
        demonstrateSharedReference(timur, appointments[2]);

        runMenu(people, patients, doctors, departments, appointments);
    }

    // ---------- Demonstrations shown at startup ----------

    private static void demonstratePolymorphism(Person[] people) {
        System.out.println("##### Demo 1: displayInfo() through a Person reference #####");
        displayPeople(people);
    }

    private static void demonstrateSuperclasses(Doctor doctor) {
        System.out.println("\n##### Demo 2: superclasses and toString() #####");
        Class<?> direct = doctor.getClass().getSuperclass();
        System.out.println("Direct superclass of Doctor: " + direct.getSimpleName());
        System.out.println("Indirect superclass of Doctor: " + direct.getSuperclass().getSimpleName());

        // The variable type is Object, but Doctor's toString() runs.
        Object object = doctor;
        System.out.println(object.toString());
    }

    private static void demonstrateSharedReference(Doctor doctor, Appointment appointment) {
        System.out.println("\n##### Demo 3: the appointment refers to the same Doctor object #####");
        System.out.println("Before the change:");
        appointment.displayInfo();
        doctor.setSpecialization("Pediatrics");
        System.out.println("\nAfter doctor.setSpecialization(\"Pediatrics\"):");
        appointment.displayInfo();
    }

    // ---------- Menu ----------

    private static void runMenu(Person[] people, Patient[] patients, Doctor[] doctors,
                                Department[] departments, Appointment[] appointments) {
        boolean running = true;
        while (running) {
            printMenu();
            if (!SCANNER.hasNextLine()) {
                System.out.println("\nNo more input. Goodbye!");
                return;
            }
            int choice = readInt();
            System.out.println();

            switch (choice) {
                case 1:
                    displayPeople(patients);
                    break;
                case 2:
                    displayPeople(doctors);
                    break;
                case 3:
                    for (Department department : departments) {
                        department.displayInfo();
                    }
                    break;
                case 4:
                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                    }
                    break;
                case 5:
                    showPersonById(people);
                    break;
                case 6:
                    chargePatient(patients);
                    break;
                case 7:
                    payPatientBill(patients);
                    break;
                case 8:
                    updateSpecialization(doctors);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Error: enter a menu number from 0 to 8.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Hospital Management System =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
    }

    private static void displayPeople(Person[] people) {
        for (Person person : people) {
            person.displayInfo();
        }
    }

    private static void showPersonById(Person[] people) {
        System.out.print("Person ID: ");
        Person person = findById(people, readInt());
        if (person == null) {
            System.out.println("Error: no person with this ID.");
            return;
        }
        person.displayInfo();
    }

    private static void chargePatient(Patient[] patients) {
        System.out.print("Patient ID: ");
        Patient patient = (Patient) findById(patients, readInt());
        if (patient == null) {
            System.out.println("Error: no patient with this ID.");
            return;
        }
        System.out.print("Charge amount: ");
        if (patient.addCharge(readDouble())) {
            System.out.println("Success: charge added.");
        } else {
            System.out.println("Error: charge rejected. Enter a positive number, for example 1500.50.");
        }
        printBalance(patient);
    }

    private static void payPatientBill(Patient[] patients) {
        System.out.print("Patient ID: ");
        Patient patient = (Patient) findById(patients, readInt());
        if (patient == null) {
            System.out.println("Error: no patient with this ID.");
            return;
        }
        printBalance(patient);
        System.out.print("Payment amount: ");
        if (patient.payBill(readDouble())) {
            System.out.println("Success: payment accepted.");
        } else {
            System.out.println("Error: payment rejected. Enter a positive number not above the balance.");
        }
        printBalance(patient);
    }

    private static void updateSpecialization(Doctor[] doctors) {
        System.out.print("Doctor ID: ");
        Doctor doctor = (Doctor) findById(doctors, readInt());
        if (doctor == null) {
            System.out.println("Error: no doctor with this ID.");
            return;
        }
        System.out.print("New specialization: ");
        if (doctor.setSpecialization(readLine())) {
            System.out.println("Success: " + doctor.getName() + " now works in "
                    + doctor.getSpecialization() + ".");
        } else {
            System.out.println("Error: specialization must not be blank. It stays "
                    + doctor.getSpecialization() + ".");
        }
    }

    private static void printBalance(Patient patient) {
        System.out.println(String.format(Locale.US, "Balance of %s: %.2f",
                patient.getName(), patient.getOutstandingBalance()));
    }

    /** Works for Person[], Patient[] and Doctor[]. Returns null if nobody has this ID. */
    private static Person findById(Person[] people, int id) {
        for (Person person : people) {
            if (person.hasId(id)) {
                return person;
            }
        }
        return null;
    }

    // ---------- Input: the program reads a whole line, then checks it ----------

    private static String readLine() {
        return SCANNER.hasNextLine() ? SCANNER.nextLine() : "";
    }

    /** Returns INVALID_NUMBER if the line is not exactly one whole number. */
    private static int readInt() {
        Scanner line = new Scanner(readLine()).useLocale(Locale.US);
        if (!line.hasNextInt()) {
            return INVALID_NUMBER;
        }
        int number = line.nextInt();
        return line.hasNext() ? INVALID_NUMBER : number;
    }

    /**
     * Returns NaN if the line is not exactly one number; Patient rejects NaN.
     * Locale.US makes 1500.50 (with a dot) valid input on any computer.
     */
    private static double readDouble() {
        Scanner line = new Scanner(readLine()).useLocale(Locale.US);
        if (!line.hasNextDouble()) {
            return Double.NaN;
        }
        double number = line.nextDouble();
        return line.hasNext() ? Double.NaN : number;
    }
}
