import java.util.ArrayList;
import java.util.List;

public class PaymentProcessor {

    private final List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment payment) {
        this.payments.add(payment);
    }

    public List<Payment> getPayments() {
        return this.payments;
    }

    public List<Payment> getPaymentsByStatus(Status status) {
        return this.payments.stream()
                .filter(payment -> payment.getStatus() == status)
                .toList();
    }

    public long getPaymentsCount() {
        return this.payments.size();
    }

    public double getTotalAmountOfSuccessfulPayments() {
        return this.payments.stream()
                .filter(payment -> payment.getStatus() == Status.SUCCESS)
                .mapToDouble(Payment::getAmount)
                .sum();
    }

    public double getAverageAmountOfSuccessfulPayments() {
        return this.payments.stream()
                .filter(payment -> payment.getStatus() == Status.SUCCESS)
                .mapToDouble(Payment::getAmount)
                .average()
                .orElse(0);
    }

    public List<Payment> getPaymentsByAmountDescending() {
        return this.payments.stream()
                .sorted((o1, o2) -> Double.compare(o2.getAmount(), o1.getAmount()))
                .toList();
    }
}
