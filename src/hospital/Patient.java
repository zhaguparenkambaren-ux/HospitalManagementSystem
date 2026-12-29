package hospital;

import java.util.Locale;

public class Patient extends Person implements Billable {
    private static final String DEFAULT_DIAGNOSIS = "Not assigned";

    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = DEFAULT_DIAGNOSIS;
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidDiagnosis(diagnosis) ? diagnosis.trim() : DEFAULT_DIAGNOSIS;
        this.outstandingBalance = isValidBalance(outstandingBalance) ? outstandingBalance : 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    // There is no balance setter: the balance changes only through addCharge and payBill.
    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidDiagnosis(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    /** Uses the protected field id inherited from Person. */
    public String getPatientCode() {
        return "PAT-" + id;
    }

    @Override
    public boolean addCharge(double amount) {
        // The sum of two finite doubles can still overflow to Infinity.
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("--- Patient " + getPatientCode() + " ---");
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println(String.format(Locale.US, "Outstanding balance: %.2f", outstandingBalance));
    }

    @Override
    public String toString() {
        // name and age are private in Person, so they are read through getters.
        return String.format(Locale.US,
                "Patient{id=%d, name='%s', age=%d, diagnosis='%s', outstandingBalance=%.2f}",
                id, getName(), getAge(), diagnosis, outstandingBalance);
    }

    private static boolean isValidDiagnosis(String diagnosis) {
        return diagnosis != null && !diagnosis.isBlank();
    }

    private static boolean isValidBalance(double balance) {
        return Double.isFinite(balance) && balance >= 0;
    }

    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
}
