package hospital;

/** Anything that can be charged and can pay its bill. */
public interface Billable {
    boolean addCharge(double amount);

    boolean payBill(double amount);
}
