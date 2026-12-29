package hospital;

/**
 * Association: refers to an existing Patient and an existing Doctor.
 * Composition: creates and owns its AppointmentDetails.
 */
public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("An appointment needs an existing patient and doctor.");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void displayInfo() {
        System.out.println("=== Appointment ===");
        details.displayInfo();
        patient.displayInfo();
        doctor.displayInfo();
    }

    @Override
    public String toString() {
        return "Appointment{patient=" + patient + ", doctor=" + doctor + ", details=" + details + "}";
    }
}
