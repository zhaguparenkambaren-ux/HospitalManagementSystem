package hospital;

/**
 * Aggregation: a department refers to doctors that were created elsewhere.
 * The doctors keep existing if the department is removed.
 */
public class Department {
    private static final String DEFAULT_NAME = "Unnamed department";

    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = isValidName(name) ? name.trim() : DEFAULT_NAME;
        // Copies the array, not the doctors: the elements are the same Doctor objects.
        this.doctors = doctors != null ? doctors.clone() : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name.trim();
        return true;
    }

    public void displayInfo() {
        System.out.println("=== Department: " + name + " ===");
        if (doctors.length == 0) {
            System.out.println("No doctors in this department.");
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                doctor.displayInfo();
            }
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name + "', doctors=" + doctors.length + "}";
    }

    private static boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }
}
